public record DuplicatedHeaderColumn(
        int line,
        int col,
        String originalLine) implements SemanticError {

    @Override
    public String message() {
        return "Column names can't be duplicated";
    }
}
