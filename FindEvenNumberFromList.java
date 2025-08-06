import java.util.*;
public class FindEvenNumberFromList{
public static void main(String[]args){
List<Integer>list=Arrays.asList(3,5,7,4,8);
list.stream().filter(num->num%2==0).forEach(System.out::println);
}
}