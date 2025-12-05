public record EmptyFileError(int line, int col) implements SemanticError {

    @Override
    public String message() {
        return "Csv file is empty";
    }
}