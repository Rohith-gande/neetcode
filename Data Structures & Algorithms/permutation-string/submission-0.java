
class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n1 = s1.length();
        int n2 = s2.length();

        if (n1 > n2) return false;

        int k = n1;
        int freq[] = new int[26];

        for (int i = 0; i < n1; i++) {
            freq[s1.charAt(i) - 'a']++;
        }

        int l = 0;

        for (int r = 0; r < n2; r++) {

            char ch = s2.charAt(r);
            freq[ch - 'a']--;

            if (r - l + 1 == k) {

                if (check(freq)) {
                    return true;
                }

                char cl = s2.charAt(l);
                freq[cl - 'a']++;

                l++;
            }
        }

        return false;
    }

    public boolean check(int freq[]) {
        for (int i = 0; i < 26; i++) {
            if (freq[i] != 0) {
                return false;
            }
        }

        return true;
    }
}
