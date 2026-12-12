class Solution {
    public boolean isIsomorphic(String s, String t) {
       int[] mapST = new int[256];
       int[] mapTS = new int[256];
       for(int i = 0;i<s.length();i++){
        char sChar = s.charAt(i);
        char tChar = t.charAt(i);
        if(mapST[sChar]!=mapTS[tChar]){
            return false;
        }
        mapST[sChar]=i+1;
        mapTS[tChar]=i+1;

       }
       return true;
    }
}