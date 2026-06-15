package concepts.InterviewQuestion.codingQuestion.DesignPattern.BuilderPattern;

public class Computer {

    private String cpu;
    private int ram;
    private int storage;
    private boolean bluetooth;
    private boolean wifi;

    private Computer(Builder builder) {
        this.cpu = builder.cpu;
        this.ram = builder.ram;
        this.storage = builder.storage;
        this.bluetooth = builder.bluetooth;
        this.wifi = builder.wifi;
    }

    @Override
    public String toString() {
        return "Computer{" +
                "cpu='" + cpu + '\'' +
                ", ram=" + ram +
                ", storage=" + storage +
                ", bluetooth=" + bluetooth +
                ", wifi=" + wifi +
                '}';
    }

    public static class Builder {

        // Required fields
        private String cpu;
        private int ram;

        // Optional fields
        private int storage;
        private boolean bluetooth;
        private boolean wifi;

        public Builder(String cpu, int ram) {
            this.cpu = cpu;
            this.ram = ram;
        }

        public Builder storage(int storage) {
            this.storage = storage;
            return this;
        }

        public Builder bluetooth(boolean bluetooth) {
            this.bluetooth = bluetooth;
            return this;
        }

        public Builder wifi(boolean wifi) {
            this.wifi = wifi;
            return this;
        }

        public Computer build() {
            return new Computer(this);
        }
    }
}
