package lecture;

public interface AnotherInt {

    String NAME = "name";

    void in2Method();

    void m1();

    default void defMethod() {
        System.out.println("defMethod");
    }

    private void privateMethod() {
        System.out.println("privateMethod");
    }

}
