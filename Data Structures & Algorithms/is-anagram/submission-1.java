class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;
        int[] s_chars = new int[26];
        int[] t_chars = new int[26];

        for(int i=0; i<s.length(); i++){
            s_chars[s.charAt(i) - 'a']++;
            t_chars[t.charAt(i) - 'a']++;
        }

        return Arrays.equals(s_chars, t_chars);
        
    }
}