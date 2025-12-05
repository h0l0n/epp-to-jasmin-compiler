public record WrongNumberOfFieldsError(
        int line,
        int col,
        int expected,
        int got,
        String originalLine) implements SemanticError {

    @Override
    public String message() {
        return "Expected " + expected + " fields but got " + got;
    }
}
