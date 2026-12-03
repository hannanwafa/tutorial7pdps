package tuto7;

import java.util.*;

public class Main 
{

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of test cases : ");
        int T = sc.nextInt();

        while (T-- > 0) 
        {

            System.out.print("\nEnter the input : ");
            String input = sc.next();

            Stack<Character> stack = new Stack<>();
            Queue<Character> queue = new LinkedList<>();

            
            for (int i = 0; i < input.length(); i++) 
            {

                char ch = input.charAt(i);

                if (ch == '*') 
                {

                    if (!stack.isEmpty()) 
                    {
                        queue.add(stack.pop());
                    }

                } 
                else
                {
                    stack.push(ch);
                }
            }

            System.out.println("\n--- Processing Result ---");

            System.out.print("Stack: [ ");

            for (int i = stack.size() - 1; i >= 0; i--) 
            {
                System.out.print(stack.get(i) + " ");
            }

            System.out.println("]");

            System.out.print("Queue: [ ");

            for (char c : queue) 
            {
                System.out.print(c + " ");
            }

            System.out.println("]");

            System.out.print("Final Output: [ ");

            for (int i = stack.size() - 1; i >= 0; i--)
            {
                System.out.print(stack.get(i) + " ");
            }

            System.out.print("] [ ");

            for (char c : queue)
            {
                System.out.print(c + " ");
            }

            System.out.println("]");
        }

        sc.close();
    }
}
