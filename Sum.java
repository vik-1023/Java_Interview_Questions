@FunctionalInterface
interface AddInterface{
public void add(int a,int b);
}
public class Sum{
public static void main(String[]args){
AddInterface ai=(a,b)->System.out.println(a+b);
ai.add(5,5);
}
}