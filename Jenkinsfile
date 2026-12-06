pipeline {
    agent any

    options {
        timestamps()
        disableConcurrentBuilds()
    }

    environment {
        SERVICE_ID = 'spring_hr_api'
        SERVICE_NAME = 'Spring HR API'
        SERVICE_DESCRIPTION = 'Spring Boot HR API'
        DEPLOY_DIR = 'D:\\microservices\\spring-hr-api'
        PORT = '5060'

        JAVA_HOME = 'D:\\java\\jdk-17.0.5+8'
        PATH = "${JAVA_HOME}\\bin;${env.PATH}"
        VAULT_PATH = '/v1/secret/data/global'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

stage('Verificar servicio puerto 7360') {
    steps {
        powershell '''
            $port = 7360

            Write-Host "Verificando puerto $port..."

            $connection = Get-NetTCPConnection -LocalPort $port -State Listen -ErrorAction SilentlyContinue

            if ($connection) {
                $processId = $connection[0].OwningProcess
                $process = Get-Process -Id $processId -ErrorAction SilentlyContinue

                Write-Host "Puerto $port activo."
                Write-Host "PID: $processId"
                Write-Host "Proceso: $($process.ProcessName)"
            } else {
                Write-Host "ERROR: No hay servicio escuchando en el puerto $port."
                exit 1
            }

            $result = Test-NetConnection -ComputerName localhost -Port $port -WarningAction SilentlyContinue

            if ($result.TcpTestSucceeded) {
                Write-Host "Conexion TCP exitosa en localhost:$port"
            } else {
                Write-Host "ERROR: No se pudo conectar al puerto $port."
                exit 1
            }
            Get-CimInstance Win32_Process -Filter "ProcessId = 16484" |
    Select-Object ProcessId, CommandLine |
    Format-List
        '''
    }
}
        stage('Environment') {
            steps {
                bat '''
                    @echo off
                    echo ===== Java =====
                    echo JAVA_HOME=%JAVA_HOME%
                    "%JAVA_HOME%\\bin\\java.exe" -version
                    if errorlevel 1 exit /b 1

                    echo ===== Git =====
                    git --version
                    if errorlevel 1 exit /b 1

                    echo ===== Gradle project =====
                    if not exist build.gradle (
                        echo ERROR: build.gradle not found
                        exit /b 1
                    )
                    if not exist gradlew.bat (
                        echo ERROR: Gradle wrapper not found
                        exit /b 1
                    )
                '''
            }
        }

        stage('Gradle Version') {
            steps {
                bat '''
                    @echo off
                    call gradlew.bat --no-daemon --version
                    if errorlevel 1 (
                        echo ERROR: Gradle wrapper failed
                        exit /b 1
                    )
                '''
            }
        }

        stage('Build Spring Boot JAR') {
            steps {
                bat '''
                    @echo off
                    call gradlew.bat --no-daemon clean bootJar -x test
                    if errorlevel 1 (
                        echo ERROR: Spring Boot build failed
                        exit /b 1
                    )
                '''
            }
        }

        stage('Verify Build') {
            steps {
                powershell '''
                    $ErrorActionPreference = "Stop"

                    $artifactDir = Join-Path $env:WORKSPACE "build\\libs"
                    $artifacts = @(
                        Get-ChildItem -Path $artifactDir -Filter "*.jar" -File |
                            Where-Object { $_.Name -notlike "*-plain.jar" }
                    )

                    if ($artifacts.Count -ne 1) {
                        throw "Expected one executable Spring Boot JAR in $artifactDir; found $($artifacts.Count)."
                    }

                    Write-Host "Spring Boot artifact verified: $($artifacts[0].Name)"
                '''
            }
        }

        stage('Deploy Spring Boot Service') {
            steps {
                withCredentials([
                    string(
                        credentialsId: 'VAULT_TOKEN',
                        variable: 'VAULT_TOKEN'
                    )
                ]) {
                    powershell '''
                        $ErrorActionPreference = "Stop"

                        $artifactDir = Join-Path $env:WORKSPACE "build\\libs"
                        $artifacts = @(
                            Get-ChildItem -Path $artifactDir -Filter "*.jar" -File |
                                Where-Object { $_.Name -notlike "*-plain.jar" }
                        )
                        if ($artifacts.Count -ne 1) {
                            throw "Expected one executable Spring Boot JAR; found $($artifacts.Count)."
                        }

                        $template = Join-Path $env:WORKSPACE "src\\main\\resources\\application.yml.example"
                        if (-not (Test-Path $template)) {
                            throw "Spring configuration template not found: $template"
                        }
                        if (-not $env:VAULT_ADDR -or -not $env:VAULT_TOKEN) {
                            throw "VAULT_ADDR or VAULT_TOKEN is not configured."
                        }

                        $headers = @{ "X-Vault-Token" = $env:VAULT_TOKEN }
                        $vaultUrl = "$env:VAULT_ADDR$env:VAULT_PATH"
                        $vaultResponse = Invoke-RestMethod `
                            -Method GET `
                            -Uri $vaultUrl `
                            -Headers $headers `
                            -TimeoutSec 15
                        $vault = $vaultResponse.data.data

                        Write-Host "=== VAULT KEYS RECEIVED ==="

                        if ($null -eq $vault) {
                            throw "Vault returned no data. Check VAULT_PATH and KV version."
                        }

                        $port = [int]$env:PORT
                        $yaml = Get-Content -Path $template -Raw
                        $urlYaml = ConvertTo-Json -InputObject ([string]$vault.MYSQL_URL) -Compress
                        $reportPathYaml = ConvertTo-Json -InputObject ([string]$vault.PATH_JREPORT) -Compress



                        $mysqlResponse = Invoke-RestMethod `
                            -Method GET `
                            -Uri "$env:VAULT_ADDR/v1/secret/data/MYSQL_DS" `
                            -Headers $headers

                        $mysql = $mysqlResponse.data.data
                        $urlYaml = $mysql.URL
                        $usernameYaml = $mysql.USERNAME
                        $passwordYaml = $mysql.PASSWORD
                        $yaml = $yaml.Replace(
                            'jdbc-url: "{keyvault}MYSQL_URL"',
                            "jdbc-url: $urlYaml"
                        )
                        $yaml = $yaml.Replace("port: {keyvault}PORT", "port: $port")
                        $yaml = $yaml.Replace('url: "{keyvault}MYSQL_URL"', "url: $urlYaml")
                        $yaml = $yaml.Replace("username: {keyvault}DB_USERNAME", "username: $usernameYaml")
                        $yaml = $yaml.Replace("password: {keyvault}DB_PASSWORD", "password: $passwordYaml")
                        $yaml = $yaml.Replace("jreport: {keyvault}PATH_JREPORT", "jreport: $reportPathYaml")

                        $deployDir = $env:DEPLOY_DIR
                        if (-not (Test-Path $deployDir)) {
                            New-Item -ItemType Directory -Path $deployDir -Force | Out-Null
                        }

                        $services = @(
                            Get-CimInstance Win32_Service |
                                Where-Object {
                                    $_.Name -eq $env:SERVICE_ID -or
                                    $_.DisplayName -eq $env:SERVICE_NAME
                                }
                        )
                        foreach ($service in $services) {
                            if ($service.State -ne "Stopped") {
                                Write-Host "Stopping service $($service.Name)..."
                                sc.exe stop $service.Name | Out-Null
                                if ($LASTEXITCODE -ne 0) {
                                    throw "Could not stop service $($service.Name)."
                                }

                                $deadline = (Get-Date).AddSeconds(30)
                                do {
                                    Start-Sleep -Seconds 1
                                    $current = Get-CimInstance Win32_Service `
                                        -Filter "Name='$($service.Name)'"
                                } while ($current.State -ne "Stopped" -and (Get-Date) -lt $deadline)

                                if ($current.State -ne "Stopped") {
                                    throw "Service $($service.Name) did not stop in time."
                                }
                            }

                            sc.exe delete $service.Name | Out-Null
                            if ($LASTEXITCODE -ne 0) {
                                throw "Could not remove service $($service.Name)."
                            }

                            $deleteDeadline = (Get-Date).AddSeconds(30)
                            do {
                                Start-Sleep -Seconds 1
                                $remainingService = Get-CimInstance Win32_Service |
                                    Where-Object {
                                        $_.Name -eq $env:SERVICE_ID -or
                                        $_.DisplayName -eq $env:SERVICE_NAME
                                    } |
                                    Select-Object -First 1
                            } while ($remainingService -and (Get-Date) -lt $deleteDeadline)

                            if ($remainingService) {
                                throw "Windows service $($service.Name) is still being removed."
                            }
                        }

                        $listeners = @(
                            Get-NetTCPConnection `
                                -LocalPort $port `
                                -State Listen `
                                -ErrorAction SilentlyContinue
                        )
                        if ($listeners.Count -gt 0) {
                            throw "Port $port is still in use after stopping the existing service."
                        }

                        $jarPath = Join-Path $deployDir "spring-hr-api.jar"
                        $jarTempPath = "$jarPath.new"
                        Copy-Item -Path $artifacts[0].FullName -Destination $jarTempPath -Force
                        Move-Item -Path $jarTempPath -Destination $jarPath -Force

                        $configPath = Join-Path $deployDir "application.yml"
                        $configTempPath = "$configPath.new"
                        Set-Content -Path $configTempPath -Value $yaml -Encoding UTF8
                        Move-Item -Path $configTempPath -Destination $configPath -Force

                        if (-not $env:PYTHON_HOME -or -not $env:SERVICE_MANAGER) {
                            throw "PYTHON_HOME or SERVICE_MANAGER is not configured."
                        }
                        $javaExe = Join-Path $env:JAVA_HOME "bin\\java.exe"
                        $pythonExe = Join-Path $env:PYTHON_HOME "python.exe"
                        if (-not (Test-Path $javaExe)) {
                            throw "Java executable not found: $javaExe"
                        }
                        if (-not (Test-Path $pythonExe) -or -not (Test-Path $env:SERVICE_MANAGER)) {
                            throw "Python or service manager was not found."
                        }

                        $serviceArgs = "-Dserver.port=$port -jar spring-hr-api.jar"
                        & $pythonExe `
                            $env:SERVICE_MANAGER `
                            install `
                            $env:SERVICE_ID `
                            $deployDir `
                            --name $env:SERVICE_NAME `
                            --description $env:SERVICE_DESCRIPTION `
                            --executable $javaExe `
                            --args $serviceArgs `
                            --env "JWT_PUBLIC_KEY=$($vault.JWT_PUBLIC_KEY_LOCATION)"

                        if ($LASTEXITCODE -ne 0) {
                            throw "Spring Boot Windows service configuration failed."
                        }

                        Write-Host "Spring Boot JAR and external application.yml deployed to $deployDir."
                    '''
                }
            }
        }

        stage('Start Service') {
            steps {
                bat '''
                    @echo off
                    "%PYTHON_HOME%\\python.exe" "%SERVICE_MANAGER%" start "%SERVICE_ID%"
                    if errorlevel 1 (
                        echo ERROR: Could not start Spring Boot service
                        exit /b 1
                    )
                '''
            }
        }

        stage('Verify Service') {
            steps {
                powershell '''
                    $ErrorActionPreference = "Stop"
                    $port = [int]$env:PORT
                    $maxAttempts = 20

                    for ($attempt = 1; $attempt -le $maxAttempts; $attempt++) {
                        $service = Get-CimInstance Win32_Service |
                            Where-Object {
                                $_.Name -eq $env:SERVICE_ID -or
                                $_.DisplayName -eq $env:SERVICE_NAME
                            } |
                            Select-Object -First 1

                        $listener = Get-NetTCPConnection `
                            -LocalPort $port `
                            -State Listen `
                            -ErrorAction SilentlyContinue |
                            Select-Object -First 1

                        if ($service -and $service.State -eq "Running" -and $listener) {
                            Write-Host "Spring Boot service is running and listening on port $port."
                            exit 0
                        }

                        Write-Host "Waiting for Spring Boot service ($attempt/$maxAttempts)..."
                        Start-Sleep -Seconds 3
                    }

                    throw "Spring Boot service failed to start or listen on port $port."
                '''
            }
        }
    }

    post {
        success {
            echo 'Spring HR API deployed successfully.'
            echo "Internal URL: http://127.0.0.1:${env.PORT}/"
        }

        failure {
            echo 'Spring HR API deployment FAILED.'
        }
    }
}
