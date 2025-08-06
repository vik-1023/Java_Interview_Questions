public class SecondHighestElement{
public static void main(String[]args){
int arr[]={5,8,12,8,41,7};
int max=arr[0];
for(int num:arr){
if(num>max){
max=num;
}
}
System.out.print(max);
}
}