class Solution {
    public int firstMatchingIndex(String s) {
        int j = s.length()-1;
        int i = 0;
        int ans = -1;
        while(i <= j){
            if(s.charAt(i) == s.charAt(j)){
                ans = i;
                return ans;
            }
            i++;
            j--;
        }
        return ans;
    }
}