class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int n = candies.length;
        List<Boolean> res = new ArrayList<>();
        int highest = 0;
        for(int i = 0;i<n;i++){
            if(candies[i]>highest){
                highest = candies[i];
            }
        }
        for(int i = 0;i<n;i++){
            if(candies[i]+extraCandies>=highest){
                res.add(true);
            }
            else{
                res.add(false);
            }
        }
        return res;

    }
}