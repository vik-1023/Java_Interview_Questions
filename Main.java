class MyCustomException extends Exception{
public MyCustomException(String msg){
super(msg);
}
}

public class Main{

public static void main(String[]args){
try{
int age=17;
if(age<18){
throw new MyCustomException("age must be 18 for vote");
}else{
System.out.println("you are eligable");
}

}catch(MyCustomException ex){
System.out.println("Error :"+ex.getMessage());
}

}

}