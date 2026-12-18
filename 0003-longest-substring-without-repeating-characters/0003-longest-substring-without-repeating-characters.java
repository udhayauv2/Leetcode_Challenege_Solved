class Solution {
    public int lengthOfLongestSubstring(String s) {
        int maxlen=0;
        int right=0;
        int left=0;
        Set<Character> set=new HashSet<>();
        int len=s.length();
        for(right=0;right<len;right++){
            char ch=s.charAt(right);
            while(set.contains(ch)){
                set.remove(s.charAt(left));
                left++;
            }
            set.add(ch);
            maxlen=Math.max(maxlen,(right-left+1));
        }
        return maxlen;

    }
}