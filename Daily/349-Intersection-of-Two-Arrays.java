class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        
        int j=0;
        Set<Integer> set=new HashSet<>();
        Set<Integer> intersect=new HashSet<>();

        for(int i=0;i<nums1.length;i++)
        {
            set.add(nums1[i]);
        }
        for(int i=0;i<nums2.length;i++)
        {
            if(set.contains(nums2[i]))
            {
               intersect.add(nums2[i]);
            }
        }
        int[] n1=new int[intersect.size()]; int l=0;
        for(Integer num:intersect)
        {
            n1[l++]=num;
        }
        return n1;
    }
}