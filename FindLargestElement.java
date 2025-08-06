public class FindLargestElement{
public static void findLargest(int[]arr){
int max=arr[0];
for(int num:arr){
if(num>max){
max=num;
}
}
System.out.println("maxximum elements :"+max);
}
public static void main(String[]args){
int[] arr={10, 20, 35, 2, 99};
findLargest(arr);
}
}

