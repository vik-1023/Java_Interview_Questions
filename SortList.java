import java.util.*;
public class SortList{
public static void main(String[]args){
List<String>list=Arrays.asList("v","c","a","w");
list.sort((s1,s2)->s1.compareTo(s2));
list.forEach(System.out::println);
}
}