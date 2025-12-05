public record Symbol(String name, String type, String kind) {

    @Override
    public String toString() {
        return kind + " " + type + " " + name;
    }
}
