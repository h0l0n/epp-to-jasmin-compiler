/**
 * Error cuando se usa un símbolo que no ha sido declarado previamente.
 */
public record UndefinedSymbolError(
        int line,
        int col,
        String name) implements EppSemanticError {

    @Override
    public String message() {
        return String.format("The symbol '%s' is not declared", name);
    }
}