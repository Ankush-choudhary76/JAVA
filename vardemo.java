public class vardemo {
    int x = 10; // Instance variable 
    static int y = 20; // Static variable
    void display() {
        int z = 30; // Local variable
        System.out.println("Instance variable x: " + x);
        System.out.println("Static variable y: " + y);
        System.out.println("Local variable z: " + z);
    }
    public static void main(String[] args) {
        vardemo obj = new vardemo();
        obj.display();
    }
}
