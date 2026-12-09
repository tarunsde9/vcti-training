import java.util.Scanner;

public class Solution {

    public static void main(String[] args) {
        NewBook nb = new NewBook();
        Scanner sc = new Scanner(System.in);
        String title = sc.nextLine();
        nb.setTitle(title);
        System.out.println("The title is: " + nb.getTitle());
    }
}

abstract class Book{
    String title;
    abstract void setTitle(String s);
    String getTitle(){
        return title;
    }
}

class NewBook extends Book {
    @Override
    void setTitle(String s) {
        this.title = s;
    }
}
