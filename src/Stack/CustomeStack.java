package Stack;

public class CustomeStack {

	private int[] data;
	private final static int DEFAULT_SIZE = 10;
	
	int top = -1;
	
	public CustomeStack() 
	{
		this(DEFAULT_SIZE);
		
	}
	public CustomeStack(int size) 
	{
		data = new int[size];
	}
	
	public boolean push(int item) {
		
		if(this.isFull()) {
			System.out.println("Stack over flow !!!");
			return false;
		}
		
		data[++top] = item;
		
		return true;
	}
	
	public int pop(){
		if(this.isEmpty()) {
			System.out.println("Stack underflow");
			return -1;
			
		}
		return data[top--];
	}
	
	public boolean isFull() {
		return top == data.length - 1;
	}
	
	public boolean isEmpty() {
		return top == -1;
	}

}
