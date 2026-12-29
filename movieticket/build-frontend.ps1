$ErrorActionPreference = 'Stop'
Set-Location "$PSScriptRoot/frontend"
npm install
npm run build
$static = Join-Path $PSScriptRoot 'src/main/resources/static'
New-Item -ItemType Directory -Force -Path $static | Out-Null
Get-ChildItem -Force $static | Remove-Item -Recurse -Force
Copy-Item -Path 'dist/*' -Destination $static -Recurse -Force
Write-Host 'React frontend copied into Spring Boot static resources.'
