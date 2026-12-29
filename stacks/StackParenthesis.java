import java.util.Scanner;
import java.util.Stack;

public class StackParenthesis {

    public static boolean validParentheses(String input){
        char[] input_arr = input.toCharArray();
        Stack<Character> valid_stack = new Stack<>();
        for(int i = 0; i<input_arr.length; i++){
            if(input_arr[i]== ')'){
                if(valid_stack.pop() != '(') return false;
            }
            else if(input_arr[i]== ']'){
                if(valid_stack.pop() != '[') return false;
            }
            else if(input_arr[i]== '}'){
                if(valid_stack.pop() != '{') return false;
            }
            else{
                valid_stack.push(input_arr[i]);
            }
        }
        if(valid_stack.empty()) return true;
        return false;
    }

    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        String input = s.next();
        System.out.println(validParentheses(input));
    }
}
