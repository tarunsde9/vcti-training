import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Solution {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        int n = Integer.parseInt(sc.nextLine());
        Pattern p = Pattern.compile(UsernameValidator.regularExpression);
        
        for(int i=0; i<n; i++) {
            String str = sc.nextLine();
            Matcher m = p.matcher(str);
            if(m.matches()) {
                System.out.println("Valid");
            } else {
                System.out.println("Invalid");
            }
        }        
    }
}

class UsernameValidator {
    public static final String regularExpression = "^[A-Za-z][A-Za-z0-9_]{7,29}$";
}
