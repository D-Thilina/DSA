package Search;

public class LinearSearch {

	public static void main(String[] args)
	{
		int result = elementSearch(new int[]{10, 20, 30, 40, 50, 60}, 5);
		System.out.println(result);
	}
	
	//search in the array: return the index if item exist
	//otherwise if item not found return -1
	static int elementSearch(int[] arr, int target) 
	{
		if(arr.length == 0) {
			return -1;
		}
		
		for(int i = 0; i < arr.length; i++) {
			if(arr[i] == target) {
				return i;
			}
		}
		return -1;
	}

}
