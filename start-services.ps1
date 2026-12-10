$ErrorActionPreference = 'Stop'

$root = $PSScriptRoot
$configProject = Join-Path $root 'WebConfigServer\WebConfigServer'
$eurekaProject = Join-Path $root 'Eureka\Eureka'
$configLog = Join-Path $env:TEMP 'webconfig-server.log'
$eurekaLog = Join-Path $env:TEMP 'eureka-server.log'

# Load credentials from the local, Git-ignored environment file.
$envPath = Join-Path $configProject '.env'
if (-not (Test-Path $envPath)) { throw "Missing environment file: $envPath" }
Get-Content $envPath | ForEach-Object {
    if ($_ -match '^\s*([^#=\s]+)\s*=\s*(.*)\s*$') {
        [Environment]::SetEnvironmentVariable($Matches[1], $Matches[2].Trim().Trim('"').Trim("'"), 'Process')
    }
}

$config = Start-Process -FilePath (Join-Path $configProject 'mvnw.cmd') `
    -ArgumentList 'spring-boot:run' -WorkingDirectory $configProject -WindowStyle Hidden `
    -PassThru -RedirectStandardOutput $configLog -RedirectStandardError ($configLog + '.err')
Write-Host "WebConfigServer starting (PID $($config.Id)); waiting for its health endpoint."

$ready = $false
for ($i = 0; $i -lt 90; $i++) {
    if ($config.HasExited) { throw "WebConfigServer exited. Check $configLog and $configLog.err" }
    try {
        $health = Invoke-WebRequest 'http://127.0.0.1:8080/actuator/health' -TimeoutSec 2
        if ($health.StatusCode -eq 200) { $ready = $true; break }
    } catch { }
    Start-Sleep -Seconds 1
}
if (-not $ready) { throw "WebConfigServer did not become healthy. Check $configLog and $configLog.err" }

$eureka = Start-Process -FilePath (Join-Path $eurekaProject 'mvnw.cmd') `
    -ArgumentList 'spring-boot:run' -WorkingDirectory $eurekaProject -WindowStyle Hidden `
    -PassThru -RedirectStandardOutput $eurekaLog -RedirectStandardError ($eurekaLog + '.err')
Write-Host "Eureka starting (PID $($eureka.Id)) after Config Server is healthy."
Write-Host "Logs: $configLog and $eurekaLog"
