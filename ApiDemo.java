
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ApiDemo {
    public static void main(String[] args) {
        List<Integer> list    = new ArrayList<>(List.of(1,2,3,4,5,6,7,8 ));
       Optional<Integer> res = list.stream()
            .filter(x -> x > 2 )
            .findFirst();

                 
    System.out.println(res.get());
   
    }
    
}
