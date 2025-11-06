import java.util.ArrayList;

public class Lexer {
    private final String input;
    private int currentPos = 0;
    private boolean isNewLine = false;
    ArrayList<Token> Tokens = new ArrayList<Token>();
    public Lexer(String input) {
        this.input = input;
    }

    private void append() {
        currentPos++;
    }

    private Token readIndent() {
        isNewLine = false;
        append();
        if(input.charAt(currentPos) != ' ') {
            throw new RuntimeException("Expected <space> but but received: " + input.charAt(currentPos));
        }
        append();
        return new Token(TokenType.INDENT, " ");
    }
    private Token readKey() {
        char ch = input.charAt(currentPos);
        var value = new StringBuilder();
        while (ch != ':' && ch != '\n') {
            value.append(ch);
            append();
            if(currentPos == input.length()) {
                break;
            }
            ch = input.charAt(currentPos);
        }
        return new Token(TokenType.KEY, value.toString());
    }
    private void skip() {
        char ch = input.charAt(currentPos);
        while (ch == ' ') {
            append();
            if(currentPos == input.length()) {
                break;
            }
            ch = input.charAt(currentPos);
        }
    }
    private Token nextToken(){
        char ch = input.charAt(currentPos);
        switch (ch) {
            case ':':
                append();
                isNewLine = false;
                return new Token(TokenType.COLON, ":");
            case '-':
                append();
                isNewLine = false;
                return new Token(TokenType.DASH, "-");
            case '\r':
            case '\n':
                append();
                isNewLine = true;
                return new Token(TokenType.NEWLINE, "\n");
            case ' ':
                if (isNewLine) {
                    return readIndent();
                }
                skip();
                return nextToken();
            default:
                if (Character.isLetter(ch) || ch == '_') {
                    isNewLine = false;
                    return readKey();
                }
                throw new RuntimeException("Unexpected char: " + ch);
        }
    }
    public ArrayList<Token> tokineze() {
        while (currentPos < input.length()) {
            Tokens.add(nextToken());
        }
        Tokens.add(new Token(TokenType.EOF, ""));
        return Tokens;
    }
}
