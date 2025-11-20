import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws IOException {
        String file = Files.readString(Path.of("main.yaml"));
        var lex = new Lexer(file);
        var tokens = lex.tokineze();
        var parser = new Parser(tokens);
        var obj = parser.parse();
        System.out.println("Абоба");
    }
}