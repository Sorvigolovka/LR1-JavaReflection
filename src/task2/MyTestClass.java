package task2;

public class MyTestClass {
    private int id = 42;
    private String name = "TestObject";
    protected double value = 3.14;
    public boolean active = true;

    public MyTestClass() {}

    public MyTestClass(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public double getValue() {
        return value;
    }

    public String getInfo() {
        return "MyTestClass[id=" + id + ", name=" + name + "]";
    }

    public int computeSquare() {
        return id * id;
    }

    public void resetValue() {
        value = 0.0;
        System.out.println("Value reset to 0.0");
    }

    @Override
    public String toString() {
        return "MyTestClass{id=" + id + ", name=" + name +
               ", value=" + value + ", active=" + active + "}";
    }
}
