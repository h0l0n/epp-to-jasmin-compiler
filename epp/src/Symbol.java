public record Symbol(String name, EppType type, int pos) {

    @Override
    public String toString() {
        return "Symbol(name='%s', type=%s, slot=%d)".formatted(name, type, pos);
    }

}
