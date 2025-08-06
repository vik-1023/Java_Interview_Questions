public class SmallElement{
public static void smallestElements(int[]arr){
int min=arr[0];
for(int num:arr){
if(num<min){
min=num;
}
}
System.out.println("minimum Elements :"+min);
}
public static void main(String[]args){
int arr[]={10, 20, 35, 2, 99};
smallestElements(arr);
}
}