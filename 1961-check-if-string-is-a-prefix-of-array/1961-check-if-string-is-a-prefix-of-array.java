class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String str = "";
        for(String w : words){
            str  = str + w;
            int len1 = str.length();
            int len2 = s.length();
            if(len1 == len2 && str.equals(s)) return true;
            else if(len1 > len2) return false;
        }
        return false;
    }
}