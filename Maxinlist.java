import java.util.Arrays;
import java.util.List;

public class Maxinlist {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(12, 2, 347, 54, 11);
        int max = list.stream().max(Integer::compareTo).get();
        System.out.println(max);

    }

}
