$ErrorActionPreference = 'Stop'
$projectRoot = Split-Path -Parent $PSScriptRoot

function Require-Command($commandName, $installHint) {
    if (-not (Get-Command $commandName -ErrorAction SilentlyContinue)) {
        throw "$commandName was not found on PATH. $installHint"
    }
}

Require-Command 'node' 'Install Node.js LTS from https://nodejs.org/.'
Require-Command 'npm.cmd' 'Install Node.js LTS from https://nodejs.org/.'
Require-Command 'java' 'Install Java 17 and add it to PATH.'
Require-Command 'mvn' 'Install Maven and add its bin folder to PATH.'

$frontendPath = Join-Path $projectRoot 'packages\frontend'
$apiPath = Join-Path $projectRoot 'packages\api'
$backendPath = Join-Path $projectRoot 'packages\backend'

function Invoke-Checked($commandName, $arguments, $workingDirectory, $stepName) {
    Write-Host "`n$stepName" -ForegroundColor Cyan
    Push-Location $workingDirectory
    try {
        & $commandName @arguments
        if ($LASTEXITCODE -ne 0) {
            throw "$stepName failed with exit code $LASTEXITCODE."
        }
    } finally {
        Pop-Location
    }
}

Invoke-Checked 'mvn' @('clean', 'install', '-DskipTests') $backendPath 'Installing backend with Maven'
Invoke-Checked 'npm.cmd' @('install') $frontendPath 'Installing frontend dependencies'
Invoke-Checked 'npm.cmd' @('install') $apiPath 'Installing API dependencies'
Invoke-Checked 'mvn' @('test') $backendPath 'Running backend unit tests'

Write-Host "`nAll installation steps and unit tests passed." -ForegroundColor Green

Write-Host 'Starting Enviro365 services...' -ForegroundColor Green
Write-Host 'Website: http://localhost:5173' -ForegroundColor Cyan

$backend = Start-Process powershell.exe -PassThru -WorkingDirectory $backendPath -ArgumentList @('-NoLogo', '-NoExit', '-Command', 'mvn spring-boot:run')
$api = Start-Process powershell.exe -PassThru -WorkingDirectory $apiPath -ArgumentList @('-NoLogo', '-NoExit', '-Command', 'npm.cmd run dev')
$frontend = Start-Process powershell.exe -PassThru -WorkingDirectory $frontendPath -ArgumentList @('-NoLogo', '-NoExit', '-Command', 'npm.cmd run dev')

Start-Sleep -Seconds 5
Start-Process 'http://localhost:5173'

Write-Host 'The website has been opened. Close the service windows to stop Enviro365.' -ForegroundColor Green
Write-Host 'Press Enter here to stop all services.' -ForegroundColor Yellow
[Console]::ReadLine() | Out-Null

foreach ($process in @($backend, $api, $frontend)) {
    if ($process -and -not $process.HasExited) {
        Stop-Process -Id $process.Id -Force -ErrorAction SilentlyContinue
    }
}
