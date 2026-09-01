import React, { useMemo, useState } from 'react';
import ReactDOM from 'react-dom/client';
import logo from './assets/logo.jpg';
import './styles.css';

const portfolioData = {
  investorName: 'Alicia Thompson',
  investorId: 'INV-1001',
  accountBalance: 3864500.0,
  availableCash: 2629375.0,
  holdings: [
    { symbol: 'AAPL', name: 'Apple Inc. (Stock)', type: 'Stock', quantity: 120, price: 2865.06, currency: 'ZAR' },
    { symbol: 'MSFT', name: 'Microsoft (Stock)', type: 'Stock', quantity: 85, price: 6407.88, currency: 'ZAR' },
    { symbol: 'V', name: 'Visa Inc. (Stock)', type: 'Stock', quantity: 160, price: 4343.04, currency: 'ZAR' },
    { symbol: 'BND', name: 'Vanguard Bond ETF', type: 'Bond', quantity: 220, price: 1131.23, currency: 'ZAR' },
  ],
  creditScore: 742,
  netWorth: 6493875.0,
};

const withdrawalHistory = [
  { id: 'WD-1042', date: '2026-08-12', amount: 39200, duration: 12, interestRate: 7.2, interest: 2822, status: 'Approved' },
  { id: 'WD-1031', date: '2026-07-08', amount: 67498, duration: 24, interestRate: 8.5, interest: 5731, status: 'Approved' },
  { id: 'WD-1024', date: '2026-06-14', amount: 29799, duration: 9, interestRate: 6.8, interest: 2023, status: 'Pending' },
  { id: 'WD-1017', date: '2026-05-30', amount: 81640, duration: 18, interestRate: 8.1, interest: 6589, status: 'Completed' },
];

// Validation functions
const validateSAID = (id) => id.length === 13 && /^\d+$/.test(id);
const validateEmail = (email) => /^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email);
const validatePhoneNumber = (phone) => /^\d{10}$/.test(phone.replace(/\D/g, ''));

function App() {
  const [authState, setAuthState] = useState('login'); // 'login', 'register-page1', 'register-page2', 'dashboard'
  const [showSuccessModal, setShowSuccessModal] = useState(false);
  const [successMessage, setSuccessMessage] = useState('');

  // Login state
  const [loginData, setLoginData] = useState({ username: '', password: '' });
  const [loginError, setLoginError] = useState('');

  // Registration page 1 state
  const [regPage1, setRegPage1] = useState({
    firstName: '',
    surname: '',
    saId: '',
    occupation: '',
    address: '',
    email: '',
    cellPhone: '',
  });
  const [regPage1Errors, setRegPage1Errors] = useState({});

  // Registration page 2 state
  const [regPage2, setRegPage2] = useState({
    financialGoals: '',
    riskTolerance: 'moderate',
    investmentHorizon: '5',
    creditScore: '',
    netWorth: '',
  });
  const [regPage2Errors, setRegPage2Errors] = useState({});

  // Dashboard state
  const [dashboardUser, setDashboardUser] = useState(null);
  const [userProfile, setUserProfile] = useState(null);
  const [selectedAmount, setSelectedAmount] = useState('39200');
  const [selectedDuration, setSelectedDuration] = useState('12');
  const [withdrawalReason, setWithdrawalReason] = useState('Emergency fund');
  const [withdrawalFormMessage, setWithdrawalFormMessage] = useState('');
  const [showHistory, setShowHistory] = useState(false);

  // Use user profile data if available, otherwise use default portfolio data
  const currentPortfolioData = userProfile || portfolioData;

  const totalValue = useMemo(() => {
    return currentPortfolioData.holdings.reduce((sum, item) => sum + item.quantity * item.price, 0) + currentPortfolioData.accountBalance;
  }, [currentPortfolioData]);

  const formatZAR = (value) => {
    return 'R' + value.toLocaleString('en-ZA', { minimumFractionDigits: 2, maximumFractionDigits: 2 });
  };

  // Validation for registration page 1
  const validatePage1 = () => {
    const errors = {};
    if (!regPage1.firstName.trim()) errors.firstName = 'First name is required';
    if (!regPage1.surname.trim()) errors.surname = 'Surname is required';
    if (!validateSAID(regPage1.saId)) errors.saId = 'SA ID must be 13 digits';
    if (!regPage1.occupation.trim()) errors.occupation = 'Occupation is required';
    if (!regPage1.address.trim()) errors.address = 'Physical address is required';
    if (!validateEmail(regPage1.email)) errors.email = 'Valid email address required';
    if (!validatePhoneNumber(regPage1.cellPhone)) errors.cellPhone = 'Cell phone must be 10 digits';
    return errors;
  };

  const validatePage2 = () => {
    const errors = {};
    if (!regPage2.financialGoals.trim()) errors.financialGoals = 'Financial goals are required';
    if (!regPage2.creditScore || isNaN(regPage2.creditScore)) errors.creditScore = 'Valid credit score required';
    if (!regPage2.netWorth || isNaN(regPage2.netWorth)) errors.netWorth = 'Valid net worth required';
    return errors;
  };

  const handleLoginSubmit = (event) => {
    event.preventDefault();
    if (!loginData.username.trim() || !loginData.password.trim()) {
      setLoginError('Please enter your username and password.');
      return;
    }
    setLoginError('');
    setDashboardUser(loginData.username);
    setAuthState('dashboard');
  };

  const handlePage1Submit = (event) => {
    event.preventDefault();
    const errors = validatePage1();
    if (Object.keys(errors).length > 0) {
      setRegPage1Errors(errors);
      return;
    }
    setRegPage1Errors({});
    setAuthState('register-page2');
  };

  const handlePage2Submit = (event) => {
    event.preventDefault();
    const errors = validatePage2();
    if (Object.keys(errors).length > 0) {
      setRegPage2Errors(errors);
      return;
    }
    setRegPage2Errors({});
    
    // Create user profile from registration data
    const investorId = `INV-${Math.random().toString(36).substr(2, 9).toUpperCase()}`;
    const newUserProfile = {
      investorName: `${regPage1.firstName} ${regPage1.surname}`,
      investorId: investorId,
      saId: regPage1.saId,
      occupation: regPage1.occupation,
      address: regPage1.address,
      email: regPage1.email,
      cellPhone: regPage1.cellPhone,
      accountBalance: Number(regPage2.netWorth) * 0.6, // 60% as account balance
      availableCash: Number(regPage2.netWorth) * 0.4, // 40% as available cash
      holdings: [
        { symbol: 'AAPL', name: 'Apple Inc. (Stock)', type: 'Stock', quantity: 50, price: 2865.06, currency: 'ZAR' },
        { symbol: 'BND', name: 'Vanguard Bond ETF', type: 'Bond', quantity: 100, price: 1131.23, currency: 'ZAR' },
      ],
      creditScore: Number(regPage2.creditScore),
      netWorth: Number(regPage2.netWorth),
      financialGoals: regPage2.financialGoals,
      riskTolerance: regPage2.riskTolerance,
      investmentHorizon: regPage2.investmentHorizon,
    };
    
    setUserProfile(newUserProfile);
    setSuccessMessage(`Profile successfully created, welcome to ENVIRO365`);
    setShowSuccessModal(true);
    setTimeout(() => {
      setShowSuccessModal(false);
      setDashboardUser(`${regPage1.firstName} ${regPage1.surname}`);
      setAuthState('dashboard');
    }, 2000);
  };

  const handleWithdrawalSubmit = (event) => {
    event.preventDefault();
    const amount = Number(selectedAmount);
    if (!amount || amount <= 0) {
      setWithdrawalFormMessage('Please enter a valid withdrawal amount.');
      return;
    }
    if (amount > currentPortfolioData.availableCash) {
      setWithdrawalFormMessage('Withdrawal exceeds your available cash balance.');
      return;
    }

    const interestRate = 7.4;
    const interest = (amount * interestRate * Number(selectedDuration)) / (100 * 12);
    setWithdrawalFormMessage(
      `Withdrawal request submitted: ${formatZAR(amount)} for ${selectedDuration} months. Estimated interest: ${formatZAR(interest)}.`
    );
  };

  const downloadCsv = (filename, rows) => {
    const csv = rows
      .map((row) => Object.values(row).map((value) => `"${String(value).replace(/"/g, '""')}"`).join(','))
      .join('\n');

    const blob = new Blob([csv], { type: 'text/csv;charset=utf-8;' });
    const url = URL.createObjectURL(blob);
    const link = document.createElement('a');
    link.href = url;
    link.download = filename;
    link.click();
    URL.revokeObjectURL(url);
  };

  const exportHistoryCsv = () => {
    downloadCsv('withdrawal-history.csv', [
      { RequestID: 'Request ID', Amount: 'Amount (ZAR)', Duration: 'Duration (months)', InterestRate: 'Interest Rate %', Interest: 'Interest (ZAR)', Status: 'Status', Date: 'Date' },
      ...withdrawalHistory.map((item) => ({
        RequestID: item.id,
        Amount: item.amount,
        Duration: item.duration,
        InterestRate: item.interestRate,
        Interest: item.interest,
        Status: item.status,
        Date: item.date,
      })),
    ]);
  };

  const exportCreditScoreCsv = () => {
    downloadCsv('credit-score-report.csv', [
      { Metric: 'Investor ID', Value: currentPortfolioData.investorId },
      { Metric: 'Investor Name', Value: currentPortfolioData.investorName },
      { Metric: 'Credit Score', Value: currentPortfolioData.creditScore },
      { Metric: 'Risk Band', Value: currentPortfolioData.creditScore >= 700 ? 'Low Risk' : 'Moderate Risk' },
    ]);
  };

  // Login/Register Page
  if (authState === 'login') {
    return (
      <div className="login-page">
        <div className="login-card">
          <div className="brand-row">
            <img src={logo} alt="Enviro365 logo" className="brand-logo-large" />
            <div>
              <p className="eyebrow">INVEST SMART, GROW BIGGER</p>
              <h1>Enviro365</h1>
            </div>
          </div>

          <form onSubmit={handleLoginSubmit} className="login-form">
            <label>
              Username
              <input
                type="text"
                value={loginData.username}
                onChange={(event) => setLoginData({ ...loginData, username: event.target.value })}
                placeholder="Enter username"
              />
            </label>

            <label>
              Password
              <input
                type="password"
                value={loginData.password}
                onChange={(event) => setLoginData({ ...loginData, password: event.target.value })}
                placeholder="Enter password"
              />
            </label>

            {loginError && <p className="error-text">{loginError}</p>}

            <button type="submit" className="primary-btn large-btn">
              Login
            </button>
          </form>

          <div className="form-divider">
            <span>New User?</span>
          </div>

          <button 
            type="button"
            className="secondary-btn large-btn"
            onClick={() => {
              setAuthState('register-page1');
              setLoginError('');
            }}
          >
            Create Account
          </button>
        </div>
      </div>
    );
  }

  // Registration Page 1 - Personal Information
  if (authState === 'register-page1') {
    return (
      <div className="login-page">
        <div className="login-card">
          <div className="brand-row">
            <img src={logo} alt="Enviro365 logo" className="brand-logo-large" />
            <div>
              <p className="eyebrow">Create Your Account</p>
              <h1>Step 1: Personal Information</h1>
            </div>
          </div>

          <form onSubmit={handlePage1Submit} className="login-form">
            <label>
              First Name
              <input
                type="text"
                value={regPage1.firstName}
                onChange={(e) => setRegPage1({ ...regPage1, firstName: e.target.value })}
                placeholder="Enter first name"
              />
              {regPage1Errors.firstName && <span className="error-text">{regPage1Errors.firstName}</span>}
            </label>

            <label>
              Surname
              <input
                type="text"
                value={regPage1.surname}
                onChange={(e) => setRegPage1({ ...regPage1, surname: e.target.value })}
                placeholder="Enter surname"
              />
              {regPage1Errors.surname && <span className="error-text">{regPage1Errors.surname}</span>}
            </label>

            <label>
              SA ID (13 digits)
              <input
                type="text"
                value={regPage1.saId}
                onChange={(e) => setRegPage1({ ...regPage1, saId: e.target.value.replace(/\D/g, '').slice(0, 13) })}
                placeholder="Enter 13-digit SA ID"
                maxLength="13"
              />
              {regPage1Errors.saId && <span className="error-text">{regPage1Errors.saId}</span>}
            </label>

            <label>
              Occupation
              <input
                type="text"
                value={regPage1.occupation}
                onChange={(e) => setRegPage1({ ...regPage1, occupation: e.target.value })}
                placeholder="Enter occupation"
              />
              {regPage1Errors.occupation && <span className="error-text">{regPage1Errors.occupation}</span>}
            </label>

            <label>
              Physical Address
              <input
                type="text"
                value={regPage1.address}
                onChange={(e) => setRegPage1({ ...regPage1, address: e.target.value })}
                placeholder="Enter physical address"
              />
              {regPage1Errors.address && <span className="error-text">{regPage1Errors.address}</span>}
            </label>

            <label>
              Email Address
              <input
                type="email"
                value={regPage1.email}
                onChange={(e) => setRegPage1({ ...regPage1, email: e.target.value })}
                placeholder="Enter email address"
              />
              {regPage1Errors.email && <span className="error-text">{regPage1Errors.email}</span>}
            </label>

            <label>
              Cell Phone (10 digits)
              <input
                type="tel"
                value={regPage1.cellPhone}
                onChange={(e) => setRegPage1({ ...regPage1, cellPhone: e.target.value.replace(/\D/g, '').slice(0, 10) })}
                placeholder="Enter 10-digit cell phone"
                maxLength="10"
              />
              {regPage1Errors.cellPhone && <span className="error-text">{regPage1Errors.cellPhone}</span>}
            </label>

            <button type="submit" className="primary-btn large-btn">
              Next Page
            </button>
          </form>

          <button 
            type="button"
            className="secondary-btn large-btn"
            onClick={() => setAuthState('login')}
            style={{ marginTop: '12px' }}
          >
            Back to Login
          </button>
        </div>
      </div>
    );
  }

  // Registration Page 2 - Financial Information
  if (authState === 'register-page2') {
    return (
      <div className="login-page">
        <div className="login-card">
          <div className="brand-row">
            <img src={logo} alt="Enviro365 logo" className="brand-logo-large" />
            <div>
              <p className="eyebrow">Create Your Account</p>
              <h1>Step 2: Financial Information</h1>
            </div>
          </div>

          <form onSubmit={handlePage2Submit} className="login-form">
            <label>
              Financial Goals
              <textarea
                value={regPage2.financialGoals}
                onChange={(e) => setRegPage2({ ...regPage2, financialGoals: e.target.value })}
                placeholder="Describe your financial goals"
                rows="3"
              />
              {regPage2Errors.financialGoals && <span className="error-text">{regPage2Errors.financialGoals}</span>}
            </label>

            <label>
              Risk Tolerance
              <select 
                value={regPage2.riskTolerance}
                onChange={(e) => setRegPage2({ ...regPage2, riskTolerance: e.target.value })}
              >
                <option value="conservative">Conservative</option>
                <option value="moderate">Moderate</option>
                <option value="aggressive">Aggressive</option>
              </select>
            </label>


            <label>
              Investment Horizon (years)
              <select 
                value={regPage2.investmentHorizon}
                onChange={(e) => setRegPage2({ ...regPage2, investmentHorizon: e.target.value })}
              >
                <option value="1">1 year</option>
                <option value="3">3 years</option>
                <option value="5">5 years</option>
                <option value="10">10+ years</option>
              </select>
            </label>

            <label>
              Credit Score
              <input
                type="number"
                value={regPage2.creditScore}
                onChange={(e) => setRegPage2({ ...regPage2, creditScore: e.target.value })}
                placeholder="Enter credit score (300-850)"
                min="300"
                max="850"
              />
              {regPage2Errors.creditScore && <span className="error-text">{regPage2Errors.creditScore}</span>}
            </label>

            <label>
              Net Worth (ZAR)
              <input
                type="number"
                value={regPage2.netWorth}
                onChange={(e) => setRegPage2({ ...regPage2, netWorth: e.target.value })}
                placeholder="Enter net worth in ZAR"
                min="0"
              />
              {regPage2Errors.netWorth && <span className="error-text">{regPage2Errors.netWorth}</span>}
            </label>

            <button type="submit" className="primary-btn large-btn">
              Complete Registration
            </button>
          </form>

          <button 
            type="button"
            className="secondary-btn large-btn"
            onClick={() => setAuthState('register-page1')}
            style={{ marginTop: '12px' }}
          >
            Back
          </button>
        </div>
      </div>
    );
  }

  // Success Modal
  if (showSuccessModal) {
    return (
      <div className="modal-overlay">
        <div className="modal-content">
          <div className="success-icon">✓</div>
          <h2>{successMessage}</h2>
          <p>Redirecting to your dashboard...</p>
        </div>
      </div>
    );
  }

  // Dashboard
  return (
    <main className="dashboard-shell">
      <header className="dashboard-topbar">
        <div className="brand-row">
          <img src={logo} alt="Enviro365 logo" className="brand-logo" />
          <div>
            <p className="eyebrow">Portfolio Dashboard</p>
            <h2>Enviro365</h2>
          </div>
        </div>

        <div className="header-actions">
          <span className="user-pill">Welcome, {dashboardUser || currentPortfolioData.investorName}</span>
          <button
            className="secondary-btn" 
            onClick={() => {
              setAuthState('login');
              setDashboardUser(null);
              setUserProfile(null);
              setLoginData({ username: '', password: '' });
            }}
          >
            Logout
          </button>
        </div>
      </header>

      <section className="summary-grid">
        <div className="metric-card accent">
          <span>Portfolio Value</span>
          <strong>{formatZAR(totalValue)}</strong>
        </div>
        <div className="metric-card">
          <span>Available Cash</span>
          <strong>{formatZAR(currentPortfolioData.availableCash)}</strong>
        </div>
        <div className="metric-card">
          <span>Net Worth</span>
          <strong>{formatZAR(currentPortfolioData.netWorth)}</strong>
        </div>
        <div className="metric-card">
          <span>Credit Score</span>
          <strong>{currentPortfolioData.creditScore}</strong>
        </div>
      </section>

      <section className="quick-actions">
        <button type="button" className="action-card green-card">
          <span className="icon">📊</span>
          <span>Portfolio</span>
        </button>

        <button type="button" className="action-card green-card" onClick={() => document.getElementById('withdrawal-form')?.scrollIntoView({ behavior: 'smooth' })}>
          <span className="icon">💸</span>
          <span>Withdrawal</span>
        </button>

        <button type="button" className="action-card green-card" onClick={() => setShowHistory((current) => !current)}>
          <span className="icon">🧾</span>
          <span>Withdrawal History</span>
        </button>

        <button type="button" className="action-card green-card" onClick={exportHistoryCsv}>
          <span className="icon">📥</span>
          <span>Download Withdrawal History</span>
        </button>
      </section>

      <section className="content-grid">
        <div className="panel">
          <div className="panel-header">
            <h3>Portfolio Overview</h3>
            <span className="tag">Live</span>
          </div>

          <div className="portfolio-summary">
            <div>
              <label>Investor</label>
              <strong>{currentPortfolioData.investorName}</strong>
            </div>
            <div>
              <label>Account Balance</label>
              <strong>{formatZAR(currentPortfolioData.accountBalance)}</strong>
            </div>
          </div>

          <table>
            <thead>
              <tr>
                <th>Symbol</th>
                <th>Asset</th>
                <th>Type</th>
                <th>Qty</th>
                <th>Price (ZAR)</th>
                <th>Value (ZAR)</th>
              </tr>
            </thead>
            <tbody>
              {currentPortfolioData.holdings.map((item) => (
                <tr key={item.symbol}>
                  <td>{item.symbol}</td>
                  <td>{item.name}</td>
                  <td><span className={`asset-type ${item.type.toLowerCase()}`}>{item.type}</span></td>
                  <td>{item.quantity}</td>
                  <td>{formatZAR(item.price)}</td>
                  <td>{formatZAR(item.quantity * item.price)}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>

        <div className="panel" id="withdrawal-form">
          <div className="panel-header">
            <h3>Withdrawal Form</h3>
            <span className="tag success">Open</span>
          </div>

          <form onSubmit={handleWithdrawalSubmit} className="withdrawal-form">
            <label>
              Withdrawal Amount (ZAR)
              <input type="number" value={selectedAmount} onChange={(event) => setSelectedAmount(event.target.value)} min="0" step="100" />
            </label>

            <label>
              Duration (months)
              <select value={selectedDuration} onChange={(event) => setSelectedDuration(event.target.value)}>
                <option value="6">6 months</option>
                <option value="12">12 months</option>
                <option value="18">18 months</option>
                <option value="24">24 months</option>
              </select>
            </label>

            <label>
              Reason
              <textarea rows="3" value={withdrawalReason} onChange={(event) => setWithdrawalReason(event.target.value)} />
            </label>

            <button type="submit" className="primary-btn">
              Submit Withdrawal
            </button>
          </form>

          {withdrawalFormMessage && <p className="message-box">{withdrawalFormMessage}</p>}
        </div>
      </section>

      {userProfile && (
        <section className="profile-section">
          <div className="profile-grid">
            <div className="profile-panel">
              <div className="panel-header">
                <h3>Personal Information</h3>
              </div>
              <div className="info-grid">
                <div className="info-item">
                  <label>Full Name</label>
                  <strong>{userProfile.investorName}</strong>
                </div>
                <div className="info-item">
                  <label>SA ID</label>
                  <strong>{userProfile.saId}</strong>
                </div>
                <div className="info-item">
                  <label>Occupation</label>
                  <strong>{userProfile.occupation}</strong>
                </div>
                <div className="info-item">
                  <label>Email</label>
                  <strong>{userProfile.email}</strong>
                </div>
                <div className="info-item">
                  <label>Phone</label>
                  <strong>{userProfile.cellPhone}</strong>
                </div>
                <div className="info-item">
                  <label>Address</label>
                  <strong>{userProfile.address}</strong>
                </div>
              </div>
            </div>

            <div className="profile-panel">
              <div className="panel-header">
                <h3>Financial Profile</h3>
              </div>
              <div className="info-grid">
                <div className="info-item">
                  <label>Financial Goals</label>
                  <strong>{userProfile.financialGoals}</strong>
                </div>
                <div className="info-item">
                  <label>Risk Tolerance</label>
                  <strong className="capitalize">{userProfile.riskTolerance}</strong>
                </div>
                <div className="info-item">
                  <label>Investment Horizon</label>
                  <strong>{userProfile.investmentHorizon} years</strong>
                </div>
                <div className="info-item">
                  <label>Credit Score</label>
                  <strong>{userProfile.creditScore}</strong>
                </div>
              </div>
            </div>
          </div>
        </section>
      )}

      {showHistory && (
        <section className="panel history-panel">
          <div className="panel-header history-header">
            <h3>Withdrawal History</h3>
            <button type="button" className="secondary-btn" onClick={exportHistoryCsv}>Download CSV</button>
          </div>

          <table>
            <thead>
              <tr>
                <th>Ref</th>
                <th>Date</th>
                <th>Amount (ZAR)</th>
                <th>Duration</th>
                <th>Interest Rate</th>
                <th>Interest (ZAR)</th>
                <th>Status</th>
              </tr>
            </thead>
            <tbody>
              {withdrawalHistory.map((item) => (
                <tr key={item.id}>
                  <td>{item.id}</td>
                  <td>{item.date}</td>
                  <td>{formatZAR(item.amount)}</td>
                  <td>{item.duration} months</td>
                  <td>{item.interestRate}%</td>
                  <td>{formatZAR(item.interest)}</td>
                  <td>{item.status}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </section>
      )}
    </main>
  );
}

ReactDOM.createRoot(document.getElementById('root')).render(
  <React.StrictMode>
    <App />
  </React.StrictMode>
);
