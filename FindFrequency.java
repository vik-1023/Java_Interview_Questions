public class FindFrequency{
public static void findFrequency(int[]arr, int n){
int count=0;
for(int num:arr){
if(num==n){
count++;
}
}
System.out.println(n+ ":frequency of given number is :"+count);
}
public static void main(String[]args){
int arr[]={1, 2, 3, 2, 4, 2};
int n=2;
findFrequency(arr,n);
}
}