class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> hm=new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            if(hm.containsKey(nums[i]))
            hm.put(nums[i],hm.get(nums[i])+1);
            else
            hm.put(nums[i],1);
        }
        PriorityQueue<List<Integer>> pq=new PriorityQueue<>((a,b)->a.get(1)-b.get(1));
        for(int key:hm.keySet())
        {
            pq.add(Arrays.asList(key,hm.get(key)));
            if(pq.size()>k)
            {
                pq.poll();
            }
        }
        int r[]=new int[k];
        int c=0;
        while(pq.size()>0)
        {
            r[c++]=pq.poll().get(0);
        }
        return r;
    }
}
