import java.util.stream.IntStream;
import java.util.stream.Collectors;
public class FizzBuzz {
    public static void main(String[] args){
        String res=IntStream.rangeClosed(1,15)
        .mapToObj(i->i%15==0? "FizzBuzz" :
            i%3==0? "Fizz" :
            i%5==0? "Buzz" :
            String.valueOf(i)
        ).collect(Collectors.joining(", "));
        System.out.println(res);
    }
}
