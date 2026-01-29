class ClassA {
    int a = 10;
}

class ClassB {
    int b = 20;
}

public class ClassC {
    int c = 30;

    public static void main(String[] args) {

        ClassA objA = new ClassA();
        ClassB objB = new ClassB();
        ClassC objC = new ClassC();

        System.out.println("Value of a = " + objA.a);
        System.out.println("Value of b = " + objB.b);
        System.out.println("Value of c = " + objC.c);
    }
}
