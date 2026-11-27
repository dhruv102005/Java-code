
import java.util.Scanner;
import java.util.Stack;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter parentheses string: ");
        String s = sc.nextLine();

        Stack<Integer> st = new Stack<>();
        st.push(-1);

        int max = 0;

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == '(') {
                st.push(i);
            } 
            else {
                st.pop();

                if (st.empty()) {
                    st.push(i);
                } 
                else {
                    int len = i - st.peek();

                    if (len > max) {
                        max = len;
                    }
                }
            }
        }

        System.out.println("Longest valid parentheses length: " + max);

        sc.close();
    }
}
