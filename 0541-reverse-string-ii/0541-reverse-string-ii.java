class Solution {
    public String reverseStr(String s, int k) {
        
        char[] arr = s.toCharArray();
        for(int i = 0;i<s.length();i+=2*k){
            int first = i;
            int last = Math.min(i+k-1,arr.length-1);
            while(first<last){
                char temp = arr[first];
            arr[first] = arr[last];
            arr[last] = temp;
            first++;
            last--;
            }
        }
        return new String(arr);
    }
}