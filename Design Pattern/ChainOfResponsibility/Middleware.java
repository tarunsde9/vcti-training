package ChainOfResponsibility;

public abstract class Middleware {
    Middleware next;

    abstract void function(String designation, String nationality, int age);
    void linkWith(Middleware next) {
        this.next = next;
    }
}
