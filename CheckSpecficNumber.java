public class CheckSpecficNumber{
public static void checkSpecficNumber(int[]arr,int n){
for(int num:arr){
if(num==n){
System.out.println("true");
return;
}
}
System.out.println("false");
}
public static void main(String[]args){
int n=15;
int[]arr={5, 10, 15, 20};
checkSpecficNumber(arr,n);
}
}