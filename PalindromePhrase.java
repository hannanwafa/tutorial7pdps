package tuto7;

import java.util.*;

public class PalindromePhrase 
{

    public static void main(String[] args) 
    {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of test cases: ");
        int T = Integer.parseInt(sc.nextLine());

        while (T-- > 0) 
        {

            System.out.print("\nEnter a phrase: ");
            String input = sc.nextLine();

            Stack<Character> stack = new Stack<>();
            Queue<Character> queue = new LinkedList<>();

            for (int i = 0; i < input.length(); i++)
            {

                char ch = input.charAt(i);

                if (Character.isLetterOrDigit(ch))
                {

                    ch = Character.toLowerCase(ch);

                    stack.push(ch);
                    queue.add(ch);
                }
            }

            boolean isPalindrome = true;

            while (!stack.isEmpty() && !queue.isEmpty()) 
            {

                char stackChar = stack.pop();
                char queueChar = queue.remove();

                if (stackChar != queueChar) 
                {
                    isPalindrome = false;
                    break;
                }
            }

            System.out.print("\nThe Output:");
            if (isPalindrome) {
                System.out.println("Yes");
            } else {
                System.out.println("No");
            }
        }
        
        System.out.println("\n--- All Test Cases Completed ---");

        sc.close();
    }
}
