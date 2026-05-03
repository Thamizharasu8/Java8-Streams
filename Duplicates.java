import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.List;

public class Duplicates {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(12, 2, 347, 54, 11, 11, 2);
        Set<Integer> set = new HashSet<>();
        list.stream().filter(i -> !set.add(i)).distinct()
                .forEach(System.out::println);

    }

}
