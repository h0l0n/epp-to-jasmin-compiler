public record EmptyHeaderColumnError(
        int line,
        int col,
        String originalLine) implements SemanticError {

    @Override
    public String message() {
        return "Expected not empty columns in header";
    }
}
