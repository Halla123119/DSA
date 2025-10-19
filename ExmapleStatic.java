import java.util.Arrays;
import java.util.EmptyStackException;

public class ExmapleStatic {

    public class Stack<E> {
        private static final char DEFAULT_CAPACITY = 4;
        private char topIndex;
        private E[] stackArray;

        // No-argument constructor
        Stack() {
            this(DEFAULT_CAPACITY);
        }

        // Parameterized constructor
        Stack(char initialCapacity) {
            topIndex = 0;
            stackArray = (E[]) (new Object[initialCapacity]);
        }

        // Size method
        public char getSize() {
            return topIndex;
        }

        // Expand method
        public void expandCapacity() {
            stackArray = Arrays.copyOf(stackArray, stackArray.length * 3);
        }

        // Push method
        public void push(E element) {
            if (getSize() == stackArray.length)
                expandCapacity();
            stackArray[topIndex] = element;
            topIndex++;
        }

        // isEmpty method
        public boolean isEmpty() {
            return topIndex == 0;
        }

        // Pop method
        public E pop() {
            if (isEmpty())
                throw new EmptyStackException();
            E removedElement = stackArray[--topIndex];
            stackArray[topIndex] = null;
            return removedElement;
        }

        // Peek method
        public E peek() {
            if (isEmpty())
                throw new EmptyStackException();
            return stackArray[topIndex - 1];
        }

        // Display method
        public void display() {
            if (isEmpty())
                throw new EmptyStackException();
            System.out.println("Stack elements are:");
            for (int i = 0; i < topIndex; i++)
                System.out.println(stackArray[i] + " ");
            System.out.println();
        }
    }

}

