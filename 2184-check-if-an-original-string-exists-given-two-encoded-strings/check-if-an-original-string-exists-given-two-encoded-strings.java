class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        Boolean[][][] memo = new Boolean[n + 1][m + 1][2001];
        return dfs(s1, s2, 0, 0, 0, memo);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff, Boolean[][][] memo) {
        int n = s1.length();
        int m = s2.length();

        if (i == n && j == m && diff == 0) {
            return true;
        }

        int offset = diff + 1000;
        if (offset < 0 || offset >= memo[0][0].length) {
            return false;
        }
        if (memo[i][j][offset] != null) {
            return memo[i][j][offset];
        }

        boolean ans = false;

        // Expand digits in s1
        if (i < n && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            for (int k = i; k < n && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(s1, s2, k + 1, j, diff + val, memo)) {
                    ans = true;
                    break;
                }
            }
        }
        // Expand digits in s2
        else if (j < m && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int k = j; k < m && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(s1, s2, i, k + 1, diff - val, memo)) {
                    ans = true;
                    break;
                }
            }
        }
        // s1 has extra wildcard length; match against s2's letter
        else if (diff > 0) {
            if (j < m && Character.isLetter(s2.charAt(j))) {
                ans = dfs(s1, s2, i, j + 1, diff - 1, memo);
            }
        }
        // s2 has extra wildcard length; match against s1's letter
        else if (diff < 0) {
            if (i < n && Character.isLetter(s1.charAt(i))) {
                ans = dfs(s1, s2, i + 1, j, diff + 1, memo);
            }
        }
        else {
            if (i < n && j < m && s1.charAt(i) == s2.charAt(j)) {
                ans = dfs(s1, s2, i + 1, j + 1, 0, memo);
            }
        }
        memo[i][j][offset] = ans;
        return ans;
    }
}