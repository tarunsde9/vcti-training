package Template;

public class JSON extends DataProcessor {
    @Override
    public void read() {
        System.out.println("Read file by JSON: " + this.fn);
    }

    @Override
    public void parse() {
        System.out.println("Parse file by JSON: " + this.fn);
    }

    @Override
    public void save() {
        System.out.println("Save file by JSON: " + this.fn);
    }
}
