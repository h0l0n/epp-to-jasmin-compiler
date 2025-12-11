/**
 * Error cuando el tipo calculado o derivado para un símbolo no es correcto.
 */
public record IncompatibleTypesError(int line, int col, Symbol symbol, EppType assignedType)
        implements EppSemanticError {

    @Override
    public String message() {
        return "Assigned type '%s' to '%s'".formatted(assignedType.toString(), symbol.type());
    }
}
