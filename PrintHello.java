public class PrintHello{
public static void main(String[]args){
Runnable r=()->System.out.println("hrllo lambda");
r.run();
}
}