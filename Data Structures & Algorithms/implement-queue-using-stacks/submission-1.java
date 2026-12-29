class MyQueue {
    ArrayDeque<Integer> inStack;
    ArrayDeque<Integer> outStack;

    public MyQueue() {
        inStack = new ArrayDeque<>();
        outStack = new ArrayDeque<>();
    }
    
    public void push(int x) {
        inStack.push(x);
    }
    
    public int pop() {
        if (!outStack.isEmpty()){
            return outStack.pop();
        }
        moveFromInstackToOutStack();
       
        return outStack.pop();
    }

    private void moveFromInstackToOutStack(){
        while (!inStack.isEmpty()) {
            outStack.push(inStack.pop());
        }
         if (outStack.isEmpty()) {
            throw new RuntimeException("QueueEmpty");
        }
    }
    
    public int peek() {
        if (!outStack.isEmpty()){
            return outStack.peek();
        }
        moveFromInstackToOutStack();
        return outStack.peek();

    }
    
    public boolean empty() {
        return inStack.isEmpty() && outStack.isEmpty();
    }
}

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */