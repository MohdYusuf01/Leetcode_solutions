
import java.util.*;

class MyStack {

    Queue<Integer> q1 = new LinkedList<>();
    Queue<Integer> q2 = new LinkedList<>();

    public MyStack() {
    }

    // Push element onto the top of the stack
    public void push(int x) {
        q2.offer(x);

        // Move all elements from q1 to q2
        while (!q1.isEmpty()) {
            q2.offer(q1.poll());
        }

        // Swap the queues
        Queue<Integer> temp = q1;
        q1 = q2;
        q2 = temp;
    }

    // Remove and return the top element
    public int pop() {
        return q1.poll();
    }

    // Return the top element
    public int top() {
        return q1.peek();
    }

    // Check whether the stack is empty
    public boolean empty() {
        return q1.isEmpty();
    }
}

