package Template;

public class CSV extends DataProcessor {
    @Override
    public void read() {
        System.out.println("Read file by CSV: " + this.fn);
    }

    @Override
    public void parse() {
        System.out.println("Parse file by CSV: " + this.fn);
    }

    @Override
    public void save() {
        System.out.println("Save file by CSV: " + this.fn);
    }
}
