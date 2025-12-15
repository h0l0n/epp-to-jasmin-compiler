param(
    [Parameter(Mandatory = $true)]
    [string]$file,

    # Carpeta donde están los .j
    [Parameter(Mandatory = $false)]
    [string]$jasminDir = "jasmin"
)

# JAR de Jasmin (ruta fija)
$jasminJar = "lib\jasmin.jar"

# Construye la ruta al fichero .j
$sourceFile = Join-Path $jasminDir $file
$destDir = Join-Path $jasminDir "src"

if (-not (Test-Path $sourceFile)) {
    Write-Host "No se encontro el fichero Jasmin: $sourceFile" -ForegroundColor Red
    exit 1
}

Write-Host "Ensamblando $file..." -ForegroundColor Yellow

# Ensambla el .j en su .class correspondiente
java -jar $jasminJar -d $destDir $sourceFile

if (-not $?) {
    Write-Host "Error al ensamblar el fichero Jasmin." -ForegroundColor Red
    exit 1
}

# El nombre de la clase se obtiene quitando .j y asumiendo que no usa paquetes
$className = [System.IO.Path]::GetFileNameWithoutExtension($file)

Write-Host "Ejecutando clase $className..." -ForegroundColor Yellow

# Ejecuta el .class generado dentro de /jasmin
java -cp ".;$destDir" $className

if ($?) {
    Write-Host "Ejecucion correcta" -ForegroundColor Green
}
else {
    Write-Host "Error durante la ejecucion" -ForegroundColor Red
}
