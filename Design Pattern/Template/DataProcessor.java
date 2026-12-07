package Template;

public abstract class DataProcessor {
    public String fn;
    public abstract void read();
    public abstract void parse();
    public abstract void save();

    public final void process(String fileName) {
        this.fn = fileName;
        read();
        parse();
        save();
    }
}
