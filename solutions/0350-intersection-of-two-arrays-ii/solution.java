import java.util.*;
class Solution {
    public int[] intersect(int[] nums, int[] b) {
        HashMap<Integer, Integer> map= new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            if(map.containsKey(nums[i]))
            map.put(nums[i], map.get(nums[i])+1);
            else
            map.put(nums[i], 1);
        }

        List<Integer> ll= new ArrayList<>();
        for(int i=0;i< b.length;i++)
        {
            if(map.containsKey(b[i]) && map. get(b[i])>0)
            {
                ll.add(b[i]);
                map.put(b[i], map.get(b[i])-1);
            }
        }
        int ans[]= new int[ll.size()];
        for(int i=0;i< ans.length;i++)
        {
            ans[i]= ll.get(i);
        }
        return ans;
    }
}
