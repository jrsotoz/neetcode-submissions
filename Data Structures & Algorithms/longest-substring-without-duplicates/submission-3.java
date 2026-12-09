class Solution {
    public int lengthOfLongestSubstring(String s) {
        int max = 0;
        Set<Character> dict = new HashSet<>();
        LinkedList<Character> list = new LinkedList<>();

        for(Character c : s.toCharArray()){
            if(dict.contains(c)){
                while(dict.contains(c) && !list.isEmpty()){
                    dict.remove(list.getFirst());
                    list.removeFirst();
                }
            }
            list.addLast(c);
            dict.add(c);
            max = Math.max(max, list.size());
        }

        return max;
    }
}
