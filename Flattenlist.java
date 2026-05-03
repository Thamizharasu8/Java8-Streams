import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Flattenlist {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(12, 2, 347, 54, 11, 11, 2);
        List<Integer> list1 = Arrays.asList(1, 2, 3, 11, 2);
        List<Integer> list2 = Arrays.asList(0, 25, 45);
        List<List<Integer>> flat = Arrays.asList(list, list1, list2);
        List<Integer> flatten = flat.stream().flatMap(List::stream)
                .collect(Collectors.toList());
        System.out.println(flatten);
    }

}
