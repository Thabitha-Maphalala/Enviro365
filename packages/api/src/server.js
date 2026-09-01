import express from 'express';
import cors from 'cors';
import dotenv from 'dotenv';
import axios from 'axios';

dotenv.config();

const app = express();
const port = Number(process.env.PORT || 4000);
const backendBaseUrl = process.env.BACKEND_BASE_URL || 'http://localhost:8080';

app.use(cors());
app.use(express.json());

app.get('/health', (req, res) => {
  res.json({ status: 'ok', service: 'api', backendBaseUrl });
});

app.get('/api/health', async (req, res) => {
  try {
    const response = await axios.get(`${backendBaseUrl}/api/health`);
    res.json({ status: 'ok', service: 'api', backend: response.data });
  } catch (error) {
    res.status(502).json({
      status: 'error',
      message: 'Could not reach backend',
      details: error.message,
    });
  }
});

app.get('/api/portfolio', async (req, res) => {
  try {
    const response = await axios.get(`${backendBaseUrl}/api/portfolio`);
    res.json(response.data);
  } catch (error) {
    res.status(502).json({
      status: 'error',
      message: 'Unable to fetch portfolio',
      details: error.message,
    });
  }
});

app.post('/api/withdrawals', async (req, res) => {
  try {
    const response = await axios.post(`${backendBaseUrl}/api/withdrawals`, req.body);
    res.status(response.status).json(response.data);
  } catch (error) {
    const payload = error.response?.data || { status: 'error', message: 'Withdrawal failed' };
    res.status(error.response?.status || 500).json(payload);
  }
});

app.get('/api/reports', async (req, res) => {
  try {
    const response = await axios.get(`${backendBaseUrl}/api/reports`);
    res.setHeader('Content-Type', 'text/plain; charset=utf-8');
    res.setHeader('Content-Disposition', 'attachment; filename="portfolio-report.txt"');
    res.send(response.data);
  } catch (error) {
    res.status(502).json({
      status: 'error',
      message: 'Unable to generate report',
      details: error.message,
    });
  }
});

app.listen(port, () => {
  console.log(`API running on http://localhost:${port}`);
});
