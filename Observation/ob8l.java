/*package whatever //do not write package name here */
// keyword then we will get compile
// time error due to abstract method
abstract class Demo {
    abstract void m1();
}

class Child extends Demo {
    public void m1() 
    { 
      System.out.print("Hello"); 
    }
}
class ob8l {
    public static void main(String[] args)
    {
        Child c = new Child();
        c.m1();
    }
}
