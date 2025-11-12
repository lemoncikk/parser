import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;

public class Lexer {
    private final Scanner s;
    private final ArrayList<Token> tokens = new ArrayList<>();

    public Lexer(String input) {
        s = new Scanner(input);
    }

    private void skipSpaces() {
        while(!s.eof()) {
            var ch = s.peek();
            if( ch == ' ') {
                s.next();
            }
            else {break;}
        }
    }

    private boolean lastWasColon() {
        return (!tokens.isEmpty() && tokens.getLast().type() == TokenType.COLON);
    }

    private void skipComment() {
        while(!s.eof()) {
            var ch = s.peek();
            if( ch != '\r' || ch != '\n') {
                s.next();
            }
            else {break;}
        }
    }

    private Token makeSimpleToken(TokenType type) {
        s.next();
        return new Token(type, null);
    }

    private String readString() {
        boolean flag = false;
        var str = new StringBuilder();
        char delimeter = s.next();
        while (!s.eof() && (s.peek() != delimeter || flag)) {
            flag = (s.peek() == '\\');
            str.append(s.next());
        }
        s.next();
        return str.toString();
    }
    private Token makeKeyToken() {
        var str = new StringBuilder();
        str.append(s.next());
        ArrayList<Character> NonValidChars = new ArrayList<>(
                Arrays.asList('\r','\n', '#', ':',
                        ',', '\'', '"',
                        '{', '}', ' ',
                        '[', ']', '?',
                        '*', '&', '`',
                        '>', '<', '!',
                        '@', '%'));

        while (!s.eof() && !NonValidChars.contains(s.peek())) {
            str.append(s.next());
        }
        return new Token(TokenType.KEY, str.toString());
    }

    private Token makeValueToken() {
        var str = new StringBuilder();
        str.append(s.next());
        ArrayList<Character> NonValidChars = new ArrayList<>(
                Arrays.asList('\r','\n', '#', ':',
                        ',', '\'', '"',
                        '{', '}', '[',
                        ']', '?', '*',
                        '&', '`', '>',
                        '<', '!', '@', '%'));

        while (!s.eof() && !NonValidChars.contains(s.peek())) {
            str.append(s.next());
        }
        return new Token(TokenType.VALUE, str.toString());
    }

    private Token nextToken() {
        if (s.eof()) return new Token(TokenType.EOF, null);
        if (s.atStartLine() && s.peek() == ' ') {
            int spaces = 0;
            while (!s.eof()) {
                var ch = s.peek();
                if(ch == ' ') {
                    spaces++;
                    s.next();
                }
                else {break;}
            }
            return new Token(TokenType.INDENT, spaces);
        }
        skipSpaces();
        if(s.peek() == '#') skipComment();
        var ch = s.peek();
        if (ch == ':') return makeSimpleToken(TokenType.COLON);
        if (ch == '-') return makeSimpleToken(TokenType.DASH);
        if (ch == '\n') return makeSimpleToken(TokenType.EOL);
        if (ch == '\r') {
            s.next();
            return nextToken();
        }
        if (ch == '"' || ch == '\'') {
            var str = readString();
            return (lastWasColon() ? new Token(TokenType.VALUE, str) : new Token(TokenType.KEY, str));
        }
        if (Character.isLetter(ch) || Character.isDigit(ch)
                || ch == '.'
                || ch == '~'
                || ch == '_') {
            return (lastWasColon() ? makeValueToken() : makeKeyToken());
        }
        throw new RuntimeException("Unexpected char: " + ch);
    }

    public ArrayList<Token> tokineze() {
        for (var t = nextToken(); t.type() != TokenType.EOF; t = nextToken()) {
            tokens.add(t);
        }
        return tokens;
    }
}