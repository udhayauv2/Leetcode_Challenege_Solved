class Solution {
    public int lengthOfLongestSubstring(String s) {
        int len = s.length();
        Map<Character, Integer> map = new HashMap<>();
        int left = 0;
        int max = 0;
        for(int right = 0;right < len;right++){
            char ch = s.charAt(right);
            if(map.containsKey(ch)){
                int oldpos = map.get(ch);
                if(oldpos >= left){
                    left = oldpos + 1;
                }
                
            }
            map.put(ch, right);
            max = Math.max(max , right-left+1);
            System.out.println(left+" "+ ch +" "+max);
        }
        return max;
    }
}