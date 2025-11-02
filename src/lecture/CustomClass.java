package lecture;

public abstract class CustomClass {
    private final String name;

    public CustomClass(String name) {
        this.name = name;
    }

    public abstract void print();

    protected String getName() { return name; }

    public static void main(String[] args) {
        CustomClass customClass = new CustomClass("Salavat") {
            @Override
            public void print() {
                System.out.println("Hello " + getName());
            }
        };
        customClass.print();
    }
}