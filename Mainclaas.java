public class Mainclaas {
        public static void main(String[] args) {
            // Create an object of the outer class
            ExmapleStatic example = new ExmapleStatic();

            // Create an object of the inner Stack class
            ExmapleStatic.Stack<Integer> stack = example.new Stack<>();

            // Push elements into the stack
            stack.push(10);
            stack.push(20);
            stack.push(30);

            // Display stack elements
            stack.display();

            // Peek at the top element
            System.out.println("Top element: " + stack.peek());

            // Pop one element
            System.out.println("Popped element: " + stack.pop());

            // Display stack again
            stack.display();

            // Check if empty
            System.out.println("Is stack empty? " + stack.isEmpty());
        }
    }


