package Com.java;

public class Encap {

public static void main(String[] args) {
Test1 object = new Test1();
object.setValue(1, "vijay");
System.out.println(object.geta());
}

}

class Test1 {

private int a;
private String b;

public void setValue(int a, String b) {
this.a = a;
this.b = b;
}

public int geta() {
return a;
}

}