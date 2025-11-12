import java.util.ArrayList;

public class Parser {
    private final ArrayList<Token> tokens;
    private int currentPos;

    public Parser(ArrayList<Token> tokens) {
        this.tokens = tokens;
    }

    private Token peek() {
        if(eof()) throw new RuntimeException("End of input on pos: " + currentPos);
        return tokens.get(currentPos);
    }
    private Token next() {
        if(eof()) throw new RuntimeException("End of input on pos: " + currentPos);
        return tokens.get(currentPos++);
    }

    private Token expect(TokenType type) {
        var t = peek();
        if (t.type() != type) {
            throw new RuntimeException("Expected " + type.name() + " but found " + t.type().name());
        }
        next();
        return t;
    }

    private boolean eof() {
        return tokens.get(currentPos).type() == TokenType.EOF;
    }

    public Shedule parse() {
        Token t = next();
        if (t.type() == TokenType.KEY) {
            expect(TokenType.COLON);
            parseValue();
        }
    }
}
