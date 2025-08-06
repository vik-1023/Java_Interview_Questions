import java.util.*;
public class CountOccurence{
public static void countOccurence(int[]arr){
LinkedHashMap<Integer,Integer>map=new LinkedHashMap<>();
for(int num:arr){
map.put(num,map.getOrDefault(num,0)+1);
}
System.out.println("occurence Of each Elements : "+map);
}
public static void main(String[]args){
int []arr={5,1,5,2,3,0,3,0};
countOccurence(arr);
}
}