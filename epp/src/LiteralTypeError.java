/**
 * Error cuando el tipo de un literal no es válido o no coincide con lo
 * esperado.
 */
public record LiteralTypeError(int line, int col, String literalText) implements EppSemanticError {

    @Override
    public String message() {
        return "Unexpected literal type: " + literalText;
    }
}