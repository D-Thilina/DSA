package Queue;

public class CustomQueue {
	
	private int[] data;
	private static final int DEFAULT_SIZE = 10;
	
	int rear = -1;
	
	public CustomQueue() {
		this(DEFAULT_SIZE);
	}
	
	public CustomQueue(int size) {
		this.data = new int[size];
	}
	
	
	//add The item in to Queue
	public boolean add(int item) {
		if(isFull()) {
			return false;
		}
		
		data[rear++] = item;
		return true;
	}
	
	public boolean isFull(){
		return rear == data.length -1;
		
	}
	
	public boolean isEmpty() {
		return rear == -1;
	}
	
	

}
