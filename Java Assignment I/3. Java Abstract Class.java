import java.util.Scanner;

public class Solution {

    public static void main(String[] args) {
        MyBook mb = new MyBook();
        Scanner sc = new Scanner(System.in);
        String title = sc.nextLine();
        mb.setTitle(title);
        System.out.println("The title is: " + mb.getTitle());
    }
}

abstract class Book{
    String title;
    abstract void setTitle(String s);
    String getTitle(){
        return title;
    }
}

class MyBook extends Book {
    @Override
    void setTitle(String s) {
        this.title = s;
    }
}
