import java.util.*;
public class FindEven{

public static void main(String[]args){
System.out.println("All Even Number");
List<Integer>nums=Arrays.asList(8,5,6,2,1,3,9);
nums.stream().filter(n->n%2==0).forEach(System.out::println);
}
}