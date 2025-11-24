import javax.naming.BinaryRefAddr;
import java.util.ArrayList;
import java.util.LinkedHashMap;

public class Parser {
    private final ArrayList<Token> tokens;
    private int currentPos = 0;
    private int currentIndent = 0;

    public Parser(ArrayList<Token> tokens) {
        this.tokens = tokens;
    }

    public Object parse() {
        return parseValue();
    }

    private void skipEOL() {
        while (!eof() && peek().type() == TokenType.EOL) {
            next();
        }
    }

    private Token peek() {
        if(eof()) {
            throw new RuntimeException("Parser error: eof");
        }
        return tokens.get(currentPos);
    }

    private Token next() {
        if(eof()) {
            throw new RuntimeException("Parser error: eof");
        }
        return tokens.get(currentPos++);
    }

    private boolean eof() {
        return currentPos >= tokens.size();
    }

    private Token expect(TokenType type) {
        if(peek().type() != type) {
            throw new RuntimeException("Expected " + type.name() + " token, but found:" + peek().type());
        }
        return next();
    }

    private void setCurrentIndent() {
        while(!eof()) {
            var t = peek();
            if(t.type() == TokenType.INDENT) {
                currentIndent = (int)t.value();
                next();
            } else if ( currentPos >= 1 && tokens.get(currentPos-1).type() == TokenType.EOL) {
                currentIndent = 0;
                break;
            } else {
                break;
            }
        }
    }

    private Object parseValue() {
        skipEOL();
        setCurrentIndent();
        if(eof()) return null;
        var t = peek();
        return switch (t.type()) {
            case TokenType.VALUE -> next().value().toString();
            case TokenType.DASH -> parseList(currentIndent);
            case TokenType.KEY -> parseMap(currentIndent);
            default -> throw new RuntimeException("Unexpected token" + t.type());
        };
    }

    private Object parseMap(int indent) {
        LinkedHashMap<String, Object> map = new LinkedHashMap<>();
        while(true) {
            skipEOL();
            setCurrentIndent();
            if(eof()) break;
            if(currentIndent<indent) break;
            if(peek().type() == TokenType.DASH) break;
            String text = expect(TokenType.KEY).value().toString();
            expect(TokenType.COLON);
            Object value = parseValue();
            map.put(text, value);
        }
        return map;
    }

    private  ArrayList<Object> parseList(int indent) {
        ArrayList<Object> array = new ArrayList<>();
        while(true) {
            skipEOL();
            setCurrentIndent();
            if(eof()) break;
            if(currentIndent<indent) break;
            if(peek().type() == TokenType.KEY) break;
            expect(TokenType.DASH);
            Object value = parseValue();
            array.add(value);
        }
        return array;
    }
}
