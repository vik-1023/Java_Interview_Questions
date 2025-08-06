import java.util.*;
public class ConverUpperCase{
public static void main(String[]args){
List<String>list=Arrays.asList("vikram","amit","inder");
list.stream().map(String::toUpperCase).forEach(System.out::println);
}
}