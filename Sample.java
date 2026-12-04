public class Sample {
    static void m1()
    {
        System.out.println("Hello");
    }
    public static void main(String[] args) {
        Sample s=new Test();
        s.m1();
    }
}
class Test extends Sample{ 
    static void m1(){
        System.out.println("---------");
    }
}
