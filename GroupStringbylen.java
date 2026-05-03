import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupStringbylen {
    public static void main(String[] args) {
        String arr[] = { "apple", "ball", "wall", "Thami", "cat" };
        List<String> list = Arrays.asList(arr);
        Map<Integer, List<String>> map = list.stream()
                .collect(Collectors.groupingBy(String::length));
        System.out.println(map);

    }

}
