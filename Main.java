import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        String file = Files.readString(Path.of("note.yaml"));
        var lex = new Lexer(file);
        var tokens = lex.tokineze();
        for (int i = 0; i<tokens.size(); i++) {
            System.out.println(tokens.get(i).toString());
        }
        System.out.println("Hello world!");
    }
}