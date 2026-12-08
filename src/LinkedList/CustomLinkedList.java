package LinkedList;

public class CustomLinkedList 
{
	
	private Node head;
	private Node tail;
	
	private int size;
	
	public CustomLinkedList() {
		this.size = 0;
	}


	//insert First to the linked list
	public void insertFirst(int val) {
		Node node = new Node(val);
		node.next = head;
		head = node;
		
		if(tail == null) {
			tail = head;
		}
		
		size += 1; 
	}
	
	//insert last to the linked list 
	public void insertLast(int val) {
		
		if(tail == null) {
			insertFirst(val);
		}
		else {
			Node node = new Node(val);
			tail.next = node;
			tail = node;
			
			size++;
		}

	}
	
	//insert value using index 
	public void insert(int val, int index) {
	
		if(index == 0) {
			insertFirst(val);
			return;
		}
		
		if(index == size) {
			insertLast(val);
			return;
		}
		
		Node temp = head;
		
		for(int i = 1; i < index; i++) {
			temp = temp.next;
		}
		
		Node node = new Node(val, temp.next);
		temp.next = node;
		size++;
		
	}
	
	//display all linked list value
	public void display() {
		Node temp = head;
		
		while(temp != null) {
			System.out.print(temp.value + "->");
			temp = temp.next;
		}
		System.out.print("END");
	}
	
	
	private class Node{
		private int value;
		private Node next;
		
		public Node(int value) {
			this.value = value;
		}
		public Node(int value, Node next) {
			this.value = value;
			this.next = next;
		}
		
	}
}
