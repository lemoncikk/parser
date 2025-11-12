public record Token(TokenType type, Object value) {

    @Override
    public String toString() {
        return value == null ? type.toString() : type + "(" + value + ")";
    }
}
