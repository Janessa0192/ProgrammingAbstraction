class Solution {
    public int firstUniqChar(String s) {
        
        LinkedHashMap<Character,Integer> mp = new LinkedHashMap<>();

        for(int i=0;i<s.length();i++){
            mp.put(s.charAt(i),mp.getOrDefault(s.charAt(i),0)+1);
        }

       for(int i=0;i<s.length();i++){
        char ch = s.charAt(i);

        if(mp.get(ch)==1) return i;
   
       }
       return -1;
    }
}