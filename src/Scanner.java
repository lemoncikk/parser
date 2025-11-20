public class Scanner {
    private final String input;
    private int pos = 0;
    private boolean isNewLine = false;

    public Scanner(String input) {
        this.input = input;
    }

    public boolean atStartLine() {
        return isNewLine;
    }

    public char peek() {
        if(pos >= input.length()) {
            throw new RuntimeException("Expected char, but found EOF");
        }
        return input.charAt(pos);
    }
    public char next() {
        if(pos > input.length()) {
            throw new RuntimeException("Expected char, but found EOF");
        }
        char ch = input.charAt(pos++);
        isNewLine = (ch == '\n');
        return ch;
    }
    public boolean eof() {
        return input.length() == pos;
    }
    public boolean eof(int n) {
        return input.length() + n == pos;
    }
    public boolean nextNonSpaceCharIsColon() {
        int i = pos;
        while (i < input.length() && input.charAt(i) != '\n' && input.charAt(i) != ':') i++;
        return i < input.length() && input.charAt(i) == ':';
    }
}
