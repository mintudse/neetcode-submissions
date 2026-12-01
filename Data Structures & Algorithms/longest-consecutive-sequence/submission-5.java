class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length <= 0) {
            return 0;
        }

        int length = 1; // by default, one element in sequence
        int output = -1;
        HashSet set = new HashSet<Integer>();
        for (int n : nums) {
            set.add(n);
        }

        // the intuition: find the start of seq and count up

        for (int n : nums) {
            // if (set.contains(n - 1)) {  // if its prev exists, add
            //     length++;
            //     set.remove(n - 1);
            // }
            if (!set.contains(n - 1)) { // start of a sequence
                while (set.contains(n + length)) {
                    length++;
                }
                
            }
            output = Math.max(length, output); 
            length = 1;
        }

        return output;
        
    }
}
