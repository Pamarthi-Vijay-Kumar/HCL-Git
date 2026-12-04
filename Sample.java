public class Sample {
    static void m2()
    {
        System.out.println("Hello");
    }
    public static void main(String[] args) {
        Sample s=new Test();
        s.m2();
    }
}
class Test extends Sample{ 
    static void m2(){
        System.out.println("---------");
    }
}
