param(
    [Parameter(Mandatory = $true)]
    [bool]$build = $false, 

    [Parameter(Mandatory = $true)]
    [string]$modulo,
    
    [Parameter(Mandatory = $true)]
    [string]$mainClass,

    [Parameter(Mandatory = $true)]
    [string]$fileName,

    [Parameter(Mandatory = $true)]
    [string]$destName

)

# Ruta al jar de ANTLR
$antlr = "lib\antlr4-4.13.2-complete.jar"

# Ruta al src
$sourcePath = "$modulo\src"

if ($build) {
    Write-Host "Compilando antes de ejecutar..." -ForegroundColor Yellow
    & .\build.ps1 -modulo $modulo
    if (-not $?) {
        Write-Host "No se puede ejecutar debido a errores de compilacion." -ForegroundColor Red
        exit 1
    }
}

Write-Host "Ejecutando $mainClass desde $modulo" -ForegroundColor Yellow
java -cp ".;$antlr;$sourcePath" $mainClass "$modulo\files\$fileName" "$modulo\files\jasmin\$destName"

if ($?) {
    Write-Host "Ejecucion correcta" -ForegroundColor Green
}
else {
    Write-Host "Error durante la ejecucion" -ForegroundColor Red
}
