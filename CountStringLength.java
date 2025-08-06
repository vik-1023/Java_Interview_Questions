import java.util.*;
public class CountStringLength{

public static void main(String[]args){
List<String>list=Arrays.asList("vikram","ajay","ima","divya","amit");
long l=list.stream().filter(n->n.length()>3).count();
System.out.println(l);
}
}