class Solution {
    public boolean isAnagram(String s, String t) {
        // optimal
        int sl = s.length();
        int tl = t.length();

        if(sl != tl){ //length compare
            return false;
        }

        int[] arr = new int[26];

        for(int i = 0; i < s.length(); i++) {
            arr[s.charAt(i) - 'a']++;
        }

        for(int i = 0; i < s.length(); i++) {
            arr[t.charAt(i) - 'a']--;
            if(arr[t.charAt(i) - 'a'] < 0) {
                return false;
            }
        }



        //bruteforce
        // char[] a = s.toCharArray();
        // char[] b = t.toCharArray();

        // Arrays.sort(a);
        // Arrays.sort(b);

        // if(a.length != b.length) {
        //     return false;
        // }

        // for(int i = 0; i < a.length; i++) {
        //     if(a[i] != b[i]) {
        //         return false;
        //     }
        // }

        return true;
    }
}