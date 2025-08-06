import java.util.*;
public class ConvertListToUpperCase{

public static void main(String[]args){
List<String>name=Arrays.asList("vikram","inder","amit");
name.stream().map(String::toUpperCase).forEach(System.out::println);
}
}