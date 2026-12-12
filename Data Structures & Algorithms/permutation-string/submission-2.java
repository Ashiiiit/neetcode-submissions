class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();
        int s1a[] = new int[26];
        int s2a[] = new int[26];
        if (m > n) {
    return false;
}

        for(int i=0;i<m;i++){
            s1a[s1.charAt(i)-'a']++;
            s2a[s2.charAt(i)-'a']++;
        }

        if(Arrays.equals(s1a,s2a)){
            return true;
        }

        for(int i=m;i<n;i++){
            s2a[s2.charAt(i)-'a']++;
            s2a[s2.charAt(i-m)-'a']--;

            if(Arrays.equals(s1a,s2a)){
                return true;
            }
        }

        return false;

        
    }
}
