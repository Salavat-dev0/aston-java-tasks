package lecture;

public class Animal {

    public static String name = "module1_2.Animal";

    public void say() {
        System.out.println("I'm a module1_2.Animal");
    }

    // Внутренний класс
    public class InnerClass {
        public void say() {
            System.out.println("I'm a InnerClass");
        }
    }

    // Статический вложенный класс
    public static class StaticNestedClass {
        public static void say() {
            System.out.println("I'm a StaticNestedClass");
        }
    }
}
