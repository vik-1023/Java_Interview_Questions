public class FindOddEven{
public static void checkOddEven(int[]arr){
int even=0;
int odd=0;
for(int num:arr){
if(num%2==0){
even=num;
System.out.println("even elements :"+even);
}else{
odd=num;
System.out.println("odd elements :"+odd);
}
}

}
public static void main(String[]args){
int arr[]={0,2,5,3,8};
checkOddEven(arr);
}
}