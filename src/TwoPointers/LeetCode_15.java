package TwoPointers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LeetCode_15 {

	public static void main(String[] args) {
		
		List<List<Integer>> result = findTriplet(new int[] {-5, 0, -3, 5, 1, -5, 0, 2, 1});
		System.out.println(result);
		
	}
	
	static List<List<Integer>> findTriplet(int[] nums) 
	{
		Arrays.sort(nums);
		List<List<Integer>> result = new ArrayList<>();
		
		
		for(int i = 0; i < nums.length && nums[i] <= 0; i++) {
			
			if(i == 0 || nums[i] != nums[i-1]) {
				twoSum2(nums, i, result);
			}
			
		}

		return result;
	}
	
	static void twoSum2(int[] nums, int i, List<List<Integer>> result) {
		int left = i + 1; 
		int right = nums.length - 1;
		
		while(left < right) {
			int sum = nums[i] + nums[left] + nums[right];
			
			if(sum < 0){
				left++;
			}else if(sum > 0) {
				right--;
			}else {
				result.add(Arrays.asList(nums[i], nums[left], nums[right]));
				
				left++;
                right--;
				
				while(left<right && nums[left] == nums[left - 1]) {
					left++;	
				}
			}
		}
	}

}
