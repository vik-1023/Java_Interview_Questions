class CheckSingleton{
private static CheckSingleton instance;
CheckSingleton(){

}
public static CheckSingleton getSingleton(){
if(instance==null){
instance=new CheckSingleton();
}
return instance;
}
public static void show(){
System.out.println("hello singleton");
}
}

public class TestSingleton{
CheckSingleton ob1=CheckSingleton.getSingleton();
CheckSingleton ob2=CheckSingleton.getSingleton();
ob1.show();
if(ob1==ob2){
System.out.println("Singleton class ....");
}
}