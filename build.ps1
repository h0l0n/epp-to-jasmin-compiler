param(
    [Parameter(Mandatory = $true)]
    [string]$Modulo,

    [Parameter(Mandatory = $false)]
    [bool]$GenerateAntlr = $false,

    [Parameter(Mandatory = $false)]
    [bool]$LexerParserSeparated = $false
)

# Ruta al runtime de ANTLR relativa al root
$antlr = "lib\antlr4-4.13.2-complete.jar"

# Ruta de los fuentes
$sourcePath = "$Modulo\src"

Write-Host "Compilando modulo: $Modulo" -ForegroundColor Yellow
Write-Host "Ruta fuentes: $sourcePath"
Write-Host "Usando ANTLR: $antlr"

$antlrFile = "$sourcePath\$modulo"

if ($GenerateAntlr -and $LexerParserSeparated) {
    $lexer = ($antlrFile + "Lexer.g4")
    $parser = ($antlrFile + "Parser.g4")
    antlr4 $lexer $parser -no-listener -visitor
}
elseif ($GenerateAntlr -and -not $LexerParserSeparated) {
    $grammarFile = ($antlrFile + ".g4")
    antlr4 $grammarFile -no-listener -visitor
}

javac -cp ".;$antlr" "$sourcePath\*.java"

if ($?) {
    Write-Host "Compilacion correcta de $Modulo" -ForegroundColor Green
}
else {
    Write-Host "Error al compilar $Modulo" -ForegroundColor Red
}
