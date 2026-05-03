import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class OddEven {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 4, 2, 23, 24, 22, 45, 66);
        List<Integer> evenlist = list.stream().filter(n -> n % 2 == 0).collect(Collectors.toList());
        System.out.println(evenlist);
    }

}
