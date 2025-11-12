import java.util.ArrayList;
import java.util.LinkedHashMap;

public class Lesson {
    LinkedHashMap<String, String> attributes = new LinkedHashMap<>();
    public void addAttribute(String key, String value) {
        attributes.put(key, value);
    }
}
