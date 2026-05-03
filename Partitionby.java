import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Partitionby {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(12, 2, 347, 54, 11, 11, 2);
        Map<Boolean, List<Integer>> map = list.stream()
                .collect(Collectors.partitioningBy(n -> n % 2 == 0));
        System.out.println("Even--->" + map.get(true));
        System.out.println("Odd--->" + map.get(false));
    }

}
