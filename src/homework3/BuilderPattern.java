package homework3;

class Computer {
    private final String storage;
    private final String GPU;
    private final String CPU;
    private final String RAM;

    private Computer(ComputerBuilder builder) {
        this.storage = builder.storage;
        this.GPU = builder.GPU;
        this.CPU = builder.CPU;
        this.RAM = builder.RAM;
    }

    @Override
    public String toString() {
        return "Computer [storage = " + storage + ", GPU = " + GPU  + ", CPU = " + CPU + ", RAM = " + RAM + "]";
    }

    public static class ComputerBuilder {
        private String storage;
        private String GPU;
        private String CPU;
        private String RAM;

        public ComputerBuilder storage(String storage) {
            this.storage = storage;
            return this;
        }

        public ComputerBuilder GPU(String graphicsCard) {
            this.GPU = graphicsCard;
            return this;
        }

        public ComputerBuilder CPU(String CPU) {
            this.CPU = CPU;
            return this;
        }

        public ComputerBuilder RAM(String RAM) {
            this.RAM = RAM;
            return this;
        }

        public Computer build() {
            return new Computer(this);
        }
    }

}

public class BuilderPattern {
    public static void main(String[] args) {
        Computer PC = new Computer.ComputerBuilder()
                .storage("1TB SSD")
                .GPU("NVIDIA RTX 4000")
                .CPU("Intel i9")
                .RAM("32GB")
                .build();

        System.out.println(PC);
    }
}
