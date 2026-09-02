.PHONY: help install build build-backend build-frontend run-backend run-frontend run-api run-all run-dev play clean test format info docs

# Colors for output
GREEN := \033[0;32m
BLUE := \033[0;34m
NC := \033[0m # No Color

help:
	@echo "$(BLUE)==== Enviro365 System Management ===="
	@echo "Available commands:$(NC)"
	@echo "  make install          - Install dependencies for all packages"
	@echo "  make build            - Build backend and frontend"
	@echo "  make build-backend    - Build backend only"
	@echo "  make build-frontend   - Build frontend only"
	@echo "  make run-all          - Run entire system (backend + frontend)"
	@echo "  make play             - Run the entire system and open the website"
	@echo "  make run-backend      - Run backend only"
	@echo "  make run-frontend     - Run frontend only"
	@echo "  make clean            - Clean build artifacts"
	@echo "  make test             - Run tests"
	@echo "  make help             - Show this help message"

# Install dependencies
install:
	@echo "$(GREEN)Installing dependencies...$(NC)"
	cd packages/backend && mvn clean install -DskipTests
	cd packages/frontend && npm install
	cd packages/api && npm install
	@echo "$(GREEN)Installation complete!$(NC)"

# Build backend
build-backend:
	@echo "$(GREEN)Building backend...$(NC)"
	cd packages/backend && mvn clean package -DskipTests
	@echo "$(GREEN)Backend build complete!$(NC)"

# Build frontend
build-frontend:
	@echo "$(GREEN)Building frontend...$(NC)"
	cd packages/frontend && npm run build
	@echo "$(GREEN)Frontend build complete!$(NC)"

# Build all
build: build-backend build-frontend
	@echo "$(GREEN)Build complete!$(NC)"

# Run backend
run-backend:
	@echo "$(GREEN)Starting Enviro365 Backend (Port 8080)...$(NC)"
	cd packages/backend && mvn spring-boot:run

# Run frontend
run-frontend:
	@echo "$(GREEN)Starting Enviro365 Frontend (Port 5173)...$(NC)"
	cd packages/frontend && npm run dev

# Run API server
run-api:
	@echo "$(GREEN)Starting Enviro365 API Server (Port 4000)...$(NC)"
	cd packages/api && npm run dev

# Run all services
run-all:
	@echo "$(GREEN)Starting Enviro365 Complete System...$(NC)"
	@echo "$(BLUE)Backend: http://localhost:8080$(NC)"
	@echo "$(BLUE)Frontend: http://localhost:5173$(NC)"
	@echo "$(BLUE)API: http://localhost:4000$(NC)"
	@echo "$(BLUE)H2 Console: http://localhost:8080/h2-console$(NC)"
	@echo ""
	@echo "Press Ctrl+C to stop"
	@echo ""
	@trap 'kill %1 %2 %3' EXIT; \
	$(MAKE) run-backend & \
	sleep 3 && \
	$(MAKE) run-api & \
	sleep 2 && \
	$(MAKE) run-frontend; \
	wait

# Run the complete system and open the frontend in a browser
play:
	@echo "$(GREEN)Starting Enviro365 and opening the website...$(NC)"
	@echo "$(BLUE)Website: http://localhost:5173$(NC)"
	@$(MAKE) run-all & \
	services_pid=$$!; \
	sleep 5; \
	if command -v xdg-open >/dev/null 2>&1; then \
		xdg-open http://localhost:5173 >/dev/null 2>&1 & \
	elif command -v open >/dev/null 2>&1; then \
		open http://localhost:5173 >/dev/null 2>&1 & \
	elif command -v cmd.exe >/dev/null 2>&1; then \
		cmd.exe /c start "" http://localhost:5173; \
	else \
		echo "Open http://localhost:5173 in your browser."; \
	fi; \
	wait $$services_pid

# Run backend and frontend only (no API)
run-dev:
	@echo "$(GREEN)Starting Enviro365 (Backend + Frontend)...$(NC)"
	@echo "$(BLUE)Backend: http://localhost:8080$(NC)"
	@echo "$(BLUE)Frontend: http://localhost:5173$(NC)"
	@echo "$(BLUE)H2 Console: http://localhost:8080/h2-console$(NC)"
	@echo ""
	@trap 'kill %1 %2' EXIT; \
	$(MAKE) run-backend & \
	sleep 3 && \
	$(MAKE) run-frontend; \
	wait

# Clean build artifacts
clean:
	@echo "$(GREEN)Cleaning build artifacts...$(NC)"
	cd packages/backend && mvn clean
	cd packages/frontend && npm run clean 2>/dev/null || rm -rf dist
	cd packages/api && npm run clean 2>/dev/null || rm -rf dist
	@echo "$(GREEN)Cleanup complete!$(NC)"

# Run tests
test:
	@echo "$(GREEN)Running tests...$(NC)"
	cd packages/backend && mvn test
	cd packages/frontend && npm test 2>/dev/null || echo "No tests configured for frontend"
	@echo "$(GREEN)Tests complete!$(NC)"

# Format code
format:
	@echo "$(GREEN)Formatting code...$(NC)"
	cd packages/frontend && npm run format 2>/dev/null || echo "No formatter configured for frontend"
	@echo "$(GREEN)Code formatting complete!$(NC)"

# System information
info:
	@echo "$(BLUE)==== System Information ===="
	@echo "Backend: Spring Boot 3.3.4 with H2 Database$(NC)"
	@echo "Frontend: React + Vite$(NC)"
	@echo "API: Node.js + Express$(NC)"
	@echo ""
	@echo "Key Endpoints:"
	@echo "  - Health: GET http://localhost:8080/api/health"
	@echo "  - Portfolio: GET http://localhost:8080/api/portfolio/{investorId}"
	@echo "  - Withdrawals: POST http://localhost:8080/api/withdrawals"
	@echo "  - Export CSV: GET http://localhost:8080/api/export/withdrawal-history/{investorId}"
	@echo "  - Chatbot: POST http://localhost:8080/api/chatbot/profile-created"

# Documentation
docs:
	@echo "$(BLUE)==== Enviro365 API Documentation ===="
	@echo ""
	@echo "REST Endpoints:"
	@echo ""
	@echo "1. GET /api/health"
	@echo "   - Check backend health"
	@echo ""
	@echo "2. GET /api/portfolio/{investorId}"
	@echo "   - Retrieve investor portfolio with all details"
	@echo ""
	@echo "3. POST /api/withdrawals"
	@echo "   - Process withdrawal with validation"
	@echo "   - Body: { investorId, amount, reason, durationMonths }"
	@echo ""
	@echo "4. GET /api/withdrawals/{investorId}"
	@echo "   - Get withdrawal history for investor"
	@echo ""
	@echo "5. GET /api/export/withdrawal-history/{investorId}"
	@echo "   - Export withdrawal history as CSV"
	@echo ""
	@echo "6. POST /api/chatbot/profile-created"
	@echo "   - Get chatbot (Mr Penny) profile creation message"
	@echo ""
	@echo "Business Rules:"
	@echo "  - Retirement withdrawals only allowed if age > 65"
	@echo "  - Withdrawal amount must not exceed available cash"
	@echo "  - Withdrawal amount must not exceed 90%% of balance"
	@echo "  - User must be employed"
	@echo "  - Credit score must be >= 600"
	@echo ""
	@echo "H2 Console:"
	@echo "  URL: http://localhost:8080/h2-console"
	@echo "  URL: jdbc:h2:mem:enviro365db"
	@echo "  User: sa"
	@echo "  Password: (empty)"
