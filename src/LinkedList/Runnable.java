package LinkedList;

public class Runnable {

	public static void main(String[] args) {
		
		CustomLinkedList list = new CustomLinkedList();
		list.insertLast(10);
		list.insertLast(20);
		list.insertLast(30);
		list.insertLast(50);
		list.insert(40, 3);
		
		list.display();
	}

}
