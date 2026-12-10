
import java.util.HashMap;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Store numbers and their indices
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        // Perform operations
        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];

            int idx = map.get(oldVal);

            nums[idx] = newVal;

            map.remove(oldVal);
            map.put(newVal, idx);
        }

        return nums;
    }
}
