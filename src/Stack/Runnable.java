package Stack;

public class Runnable{
	public static void main(String[] args) {
		CustomeStack stack = new CustomeStack(5);
		System.out.println(stack.top);
		stack.push(10);
		System.out.println(stack.top);
		stack.push(20);
		System.out.println(stack.top);
		stack.push(30);
		System.out.println(stack.top);
		stack.push(40);
		System.out.println(stack.top);
		stack.push(50);
		System.out.println(stack.top);
		stack.push(50);
		System.out.println(stack.top);
		System.out.println(stack.isFull());
		System.out.println(stack.isEmpty());
		
		System.out.println(stack.top);
		System.out.println(stack.pop());
		System.out.println(stack.top);
		System.out.println(stack.pop());
		System.out.println(stack.top);
		System.out.println(stack.pop());
		System.out.println(stack.top);
		System.out.println(stack.pop());
		System.out.println(stack.top);
		System.out.println(stack.pop());
		System.out.println(stack.pop());
		System.out.println(stack.isEmpty());
		
	}
}
