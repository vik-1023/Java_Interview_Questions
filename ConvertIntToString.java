import java.util.stream.Collectors;
import java.util.*;
public class ConvertIntToString{
public static void main(String[]args){
List<Integer>intList=Arrays.asList(7,9,5,7,6,4);
List<String>stringList=intList.stream().map(i->String.valueOf(i)).collect(Collectors.toList());
System.out.println(stringList);
}
}