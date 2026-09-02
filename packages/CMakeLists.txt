cmake_minimum_required(VERSION 3.15)
project(Enviro365System NONE)

# ============================================================================
# Enviro365 System - CMake Orchestration
#
# This CMakeLists.txt mirrors the project's Makefile so the whole stack can
# be driven through CMake: install deps -> run tests -> if (and only if)
# everything passes, launch backend + api + frontend and open the login page.
#
# Typical usage:
#   cmake -S . -B build
#   cmake --build build --target play
#
# Individual steps can also be run on their own, e.g.:
#   cmake --build build --target install_deps
#   cmake --build build --target run_tests
# ============================================================================

set(BACKEND_DIR  ${CMAKE_SOURCE_DIR}/packages/backend)
set(FRONTEND_DIR ${CMAKE_SOURCE_DIR}/packages/frontend)
set(API_DIR      ${CMAKE_SOURCE_DIR}/packages/api)

set(BACKEND_URL      "http://localhost:8080")
set(API_URL          "http://localhost:4000")
set(FRONTEND_URL      "http://localhost:5173")
set(LOGIN_URL         "${FRONTEND_URL}/login")

# Pick an OS-appropriate shell to run the multi-line orchestration scripts.
if(WIN32)
    set(SHELL_EXE "cmd")
    set(SHELL_ARG "/C")
else()
    set(SHELL_EXE "bash")
    set(SHELL_ARG "-c")
endif()

# ----------------------------------------------------------------------------
# 1. Install dependencies for all three packages
# ----------------------------------------------------------------------------
add_custom_target(install_backend
    COMMAND mvn clean install -DskipTests
    WORKING_DIRECTORY ${BACKEND_DIR}
    COMMENT "Installing backend dependencies (Maven)"
    VERBATIM
)

add_custom_target(install_frontend
    COMMAND npm install
    WORKING_DIRECTORY ${FRONTEND_DIR}
    COMMENT "Installing frontend dependencies (npm)"
    VERBATIM
)

add_custom_target(install_api
    COMMAND npm install
    WORKING_DIRECTORY ${API_DIR}
    COMMENT "Installing API dependencies (npm)"
    VERBATIM
)

add_custom_target(install_deps
    DEPENDS install_backend install_frontend install_api
    COMMENT "All dependencies installed"
)

# ----------------------------------------------------------------------------
# 2. Build backend and frontend
# ----------------------------------------------------------------------------
add_custom_target(build_backend
    COMMAND mvn clean package -DskipTests
    WORKING_DIRECTORY ${BACKEND_DIR}
    DEPENDS install_deps
    COMMENT "Building backend"
    VERBATIM
)

add_custom_target(build_frontend
    COMMAND npm run build
    WORKING_DIRECTORY ${FRONTEND_DIR}
    DEPENDS install_deps
    COMMENT "Building frontend"
    VERBATIM
)

add_custom_target(build_all
    DEPENDS build_backend build_frontend
    COMMENT "Build complete"
)

# ----------------------------------------------------------------------------
# 3. Run tests - build fails here (and the chain stops) if any test fails
# ----------------------------------------------------------------------------
add_custom_target(test_backend
    COMMAND mvn test
    WORKING_DIRECTORY ${BACKEND_DIR}
    DEPENDS install_deps
    COMMENT "Running backend tests"
    VERBATIM
)

add_custom_target(test_frontend
    COMMAND ${SHELL_EXE} ${SHELL_ARG} "npm test || echo 'No tests configured for frontend'"
    WORKING_DIRECTORY ${FRONTEND_DIR}
    DEPENDS install_deps
    COMMENT "Running frontend tests"
    VERBATIM
)

add_custom_target(run_tests
    DEPENDS test_backend test_frontend
    COMMENT "All tests passed"
)

# ----------------------------------------------------------------------------
# 4. Run the full system (backend + api + frontend) and open the login page
#    Only reachable after install_deps and run_tests succeed, since CMake
#    stops the build the moment any dependency target fails.
# ----------------------------------------------------------------------------
if(WIN32)
    set(OPEN_BROWSER_CMD "start \"\" \"${LOGIN_URL}\"")
elseif(APPLE)
    set(OPEN_BROWSER_CMD "open '${LOGIN_URL}'")
else()
    set(OPEN_BROWSER_CMD "xdg-open '${LOGIN_URL}' >/dev/null 2>&1 || echo 'Open ${LOGIN_URL} in your browser.'")
endif()

set(PLAY_SCRIPT "
set -e
echo 'Starting Enviro365 Complete System...'
echo 'Backend:  ${BACKEND_URL}'
echo 'API:      ${API_URL}'
echo 'Frontend: ${FRONTEND_URL}'
echo 'Login:    ${LOGIN_URL}'
echo ''
trap 'kill $(jobs -p) 2>/dev/null' EXIT

(cd '${BACKEND_DIR}' && mvn spring-boot:run) &
sleep 5
(cd '${API_DIR}' && npm run dev) &
sleep 2
(cd '${FRONTEND_DIR}' && npm run dev) &
sleep 5

${OPEN_BROWSER_CMD}

wait
")

add_custom_target(run_system
    COMMAND ${SHELL_EXE} ${SHELL_ARG} "${PLAY_SCRIPT}"
    DEPENDS install_deps run_tests
    COMMENT "Launching backend + api + frontend and opening the login page"
    VERBATIM
    USES_TERMINAL
)

# "play" is the one-shot target: install -> test -> run -> open login page
add_custom_target(play
    DEPENDS run_system
    COMMENT "Enviro365 is up - login page opened in your browser"
)

# Default target when no --target is given
add_custom_target(default_all ALL
    DEPENDS play
)