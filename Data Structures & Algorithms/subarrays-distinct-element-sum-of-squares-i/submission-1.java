class Solution {
    public int sumCounts(List<Integer> nums) {
        int ans = 0;
    	int i = 0;
        int numSize = nums.size();
    	while(i < numSize) {
    		int j = i;
    		Set<Integer> set = new HashSet<>();
    		while(j < numSize) {
    			set.add(nums.get(j));
    			int size = set.size();
        		ans = ans + (size * size);
    			j++;
    		}
    		i++;
    	}
    	return ans;
    }
}
