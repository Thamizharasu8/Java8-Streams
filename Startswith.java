import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Startswith {
    public static void main(String[] args) {
        String arr[] = { "apple", "ball", "wall", "Thami", "cat", "tap" };
        List<String> list = Arrays.asList(arr);
        List<String> startswitha = list.stream().filter(s -> s.startsWith("T") || s.startsWith("t"))
                .collect(Collectors.toList());
        System.out.println(startswitha);
    }

}
