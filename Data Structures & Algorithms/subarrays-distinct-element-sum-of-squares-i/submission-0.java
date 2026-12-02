class Solution {
    public int sumCounts(List<Integer> nums) {
        int subArrSize = 1;
        int sumOfSquares = 0;
        int len = nums.size();

        while(subArrSize <= len) {
            int l = 0;
            int r = subArrSize-1;
            int ctr = 0;

            while(r < len) {
                HashSet<Integer> subArrSet = new HashSet<>();
                while(ctr <= r) {
                    int elem = nums.get(ctr);
                    subArrSet.add(elem);

                    ctr++;
                }
                r++;
                l++;
                ctr = l;

                int subsetSize = subArrSet.size();
                sumOfSquares += subsetSize * subsetSize;
            }
            subArrSize++;
        }

        return sumOfSquares;
    }
}
