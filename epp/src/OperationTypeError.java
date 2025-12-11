public record OperationTypeError(
        int line,
        int col,
        String operator,
        EppType leftType,
        EppType rightType) implements EppSemanticError {

    @Override
    public String message() {
        return "Incompatible types in operation '%s': tried to operate %s with %s"
                .formatted(operator, leftType, rightType);
    }

}
