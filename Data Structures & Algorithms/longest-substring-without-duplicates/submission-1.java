class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int low = 0;
        int len = 0;
        HashSet<Character> has = new HashSet<>();
        for(int i=0;i<n;i++){
            while(has.contains(s.charAt(i))){
                has.remove(s.charAt(low));
                low++;
            }
            has.add(s.charAt(i));
            len = Math.max(len,i-low+1);
        }
       
    return len;
    }
}
