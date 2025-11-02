package lecture;

public class Cage extends CustomClass{

    public Cage(String name) {
        super(name);
    }

    // Анонимный класс
    AnotherInt anotherInt = new AnotherInt() {
        @Override
        public void in2Method() {

        }

        @Override
        public void m1() {

        }
    };

    @Override
    public void print() {
        System.out.println("module1_2.Cage");
    }

    public static void main(String[] args) {

        // Локальный класс
        AnotherInt anotherInt = new AnotherInt() {
            @Override
            public void in2Method() {

            }

            @Override
            public void m1() {

            }
        };
    }
}
