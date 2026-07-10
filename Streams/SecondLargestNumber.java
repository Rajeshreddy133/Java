import java.util.Comparator;
import java.util.List;
public class SecondLargestNumber {
    public static void main(String[] args){
        List<Integer>list=List.of(3,4,4,1,44,42,2);
        Integer result= list.stream()
        .sorted(Comparator.reverseOrder())
        .distinct()
        .skip(1)
        .findFirst()
        .orElse(-1);
        System.out.println(result);
    }
}
