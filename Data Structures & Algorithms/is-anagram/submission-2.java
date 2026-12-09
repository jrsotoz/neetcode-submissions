class Solution {
    public boolean isAnagram(String s, String t) {
        int[] dict = new int[26];
        for(Character c : s.toCharArray()){
            dict[c - 'a']++;
        }
        for(Character c : t.toCharArray()){
            dict[c - 'a']--;
        }
        for(int i : dict){
            if(i != 0) return false;
        }

        return true;
    }
}
