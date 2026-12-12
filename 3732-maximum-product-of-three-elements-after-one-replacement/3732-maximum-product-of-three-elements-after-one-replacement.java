
class Solution {
    public long maxProduct(int[] nums) {

        int max1 = 0;
        int max2 = 0;

        for (int num : nums) {
            num = Math.abs(num);

            if (num > max1) {
                max2 = max1;
                max1 = num;
            } 
            else if (num > max2) {
                max2 = num;
            }
        }

        return (long) max1 * max2 * 100000;
    }
}
