class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> set = new HashSet<>();
        for(int num : nums1){
            set.add(num);
        }
        Set<Integer> ls = new HashSet<>();
        for(int num : nums2){
            if(set.contains(num)) ls.add(num);

        }
        int N = ls.size();
        int[] ans = new int[N];
        int i=0;
        for(int num : ls){
            ans[i++] = num;
        }
        return ans;
    }
}