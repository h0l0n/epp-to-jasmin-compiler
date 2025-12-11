/**
 * Error cuando un símbolo se declara más de una vez en el mismo ámbito.
 */
public record SymbolRedeclarationError(
        int line,
        int col,
        Symbol symbol) implements EppSemanticError {

    @Override
    public String message() {
        return String.format("The symbol '%s' is already declared in the current scope", symbol.name());
    }
}