import java.util.*;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());

        String regex = "\\b(\\w+)(\\s+\\1\\b)+";
        Pattern p = Pattern.compile(regex, Pattern.CASE_INSENSITIVE);

        while (n-- > 0) {
            String input = sc.nextLine();
            Matcher m = p.matcher(input);
            System.out.println(m.replaceAll("$1"));
        }

        sc.close();
    }
}
