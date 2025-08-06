import java.util.*;
public class SortStringElements{
public static void main(String[]args){
List<String>names=Arrays.asList("vikram","aman","ajay");
names.sort((a,b)->a.compareTo(b));
System.out.println("sorted :"+names);
}
}