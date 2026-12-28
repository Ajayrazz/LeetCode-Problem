class SmallestInfiniteSet {
    PriorityQueue<Integer> minHeap;
    Set<Integer> set;
    int minVal = 1;
    public SmallestInfiniteSet() {
        minHeap = new PriorityQueue<>();
        set = new HashSet<>();
    }
    
    public int popSmallest() {
        if(minHeap.isEmpty()) return minVal++;
        int val = minHeap.poll();
        set.remove(val);
        return val;
    }
    
    public void addBack(int num) {
        if(num < minVal && !set.contains(num)){
            set.add(num);
            minHeap.add(num);
        }
    }
}

/**
 * Your SmallestInfiniteSet object will be instantiated and called as such:
 * SmallestInfiniteSet obj = new SmallestInfiniteSet();
 * int param_1 = obj.popSmallest();
 * obj.addBack(num);
 */