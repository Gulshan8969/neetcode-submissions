

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Arrays.sort(nums);

        List<int[]> freq = new ArrayList<>(); // {number, count}
        int count = 1;

        for (int i = 1; i <= nums.length; i++) {
            if (i < nums.length && nums[i] == nums[i - 1]) {
                count++;
            } else {
                freq.add(new int[]{nums[i - 1], count});
                count = 1;
            }
        }

        freq.sort((a, b) -> b[1] - a[1]); // highest count first

        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = freq.get(i)[0];
        }
        return result;
    }
}