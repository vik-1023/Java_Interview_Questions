import java.util.*;
public class PrintList{
public static void main(String[]args){
List<String>names=Arrays.asList("vikram","divya","ajay");
names.forEach(System.out::println);
}
}