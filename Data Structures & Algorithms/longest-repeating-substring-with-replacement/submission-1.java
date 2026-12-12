class Solution {
    public int characterReplacement(String s, int k) {
        int n = s.length();
        int maxL = 0;
        int[] freq = new int[26];
        int left =0;
        int maxfreq = 0;
        for(int right=0;right<n;right++){
            freq[s.charAt(right) - 'A']++;
            maxfreq = Math.max(maxfreq,freq[s.charAt(right) - 'A']);

            while((right-left+1)- maxfreq > k){
                freq[s.charAt(left) - 'A']--;
                left++;
            }

            maxL = Math.max(maxL,right-left+1);

        }
        return maxL;
        
    }
    }

