class Solution {
    public static String maxSubseq(String s, int k) {
        int n=s.length();
        int t=k;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            while (t>0 && sb.length()>0 && sb.charAt(sb.length()-1)<s.charAt(i)) {
                sb.deleteCharAt(sb.length() - 1);
                t--;
            }
            sb.append(s.charAt(i));
        }
        if (k>0) sb.setLength(sb.length() - t);
        return sb.toString();
    }
}
