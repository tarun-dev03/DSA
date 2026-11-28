class Solution {
    public int findContentChildren(int[] g, int[] s) {
        int i = 0, j = 0, sats = 0;
        Arrays.sort(g);
        Arrays.sort(s);

        while (j < s.length && i < g.length) {
            if (g[i] <= s[j]) {
                i++;
                sats++;
            }
            j++;
        }
        return sats;
    }
}