import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Frequency {
    public static void main(String[] args) {
        String arr[] = { "apple", "ball", "wall", "Thami", "cat", "tap", "tap", "ball" };
        List<String> list = Arrays.asList(arr);
        Map<String, Long> freq = list.stream()
                .collect(Collectors.groupingBy(word -> word, Collectors.counting()));
        System.out.println(freq);
    }

}
