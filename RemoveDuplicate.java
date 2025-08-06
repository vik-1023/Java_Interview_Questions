import java.util.*;
public class RemoveDuplicate{
public static void removeDuplicate(int[]arr){
HashSet<Integer>set=new HashSet<>();
for(int num:arr){
set.add(num);
}
System.out.println("after removing duplicate :"+set);
}
public static void main(String[]args){
int arr[]={5, 1, 2, 5, 0};
removeDuplicate(arr);
}
}