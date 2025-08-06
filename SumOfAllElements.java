public class SumOfAllElements{
public static void sumOfAllElements(int[]arr){
int sum=0;
for(int num:arr){
sum+=num;
}
System.out.println("sum of elements :"+sum);
}
public static void main(String[]args){
int []arr={1, 2, 3, 4, 5};
sumOfAllElements(arr);
}
}