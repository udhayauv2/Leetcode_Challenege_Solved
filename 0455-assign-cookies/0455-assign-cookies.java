class Solution {
    public int findContentChildren(int[] g, int[] s) {
        int cnt = 0;
        int gpnt = 0;
        int glen = g.length;
        int slen = s.length;
        int spnt = 0;
        Arrays.sort(g);
        Arrays.sort(s);
        while(gpnt < glen && spnt < slen){
            if(g[gpnt] <= s[spnt]){
                cnt++;
                gpnt++;
                spnt++;
            }else{
                spnt++;
            }
        }
        return cnt;
    }
}