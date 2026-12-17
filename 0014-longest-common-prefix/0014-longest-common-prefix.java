class Solution {
    public String longestCommonPrefix(String[] strs) {
        String res = "";
        boolean match = true;
        for (int i = 0; i < strs[0].length(); i++) {
            char current = strs[0].charAt(i);
            for (int j = 0; j < strs.length; j++) {
                if (i== strs[j].length()) {
                    match=false;
                    break;
                }

                if (current == strs[j].charAt(i)) {
                    current =  strs[j].charAt(i);
                }
                else{
                    match = false;
                    break;
                }

            }
            if(match == false){
                break;
           }
           else{
            res+=current;
           }
        }
        return res;
    }
}