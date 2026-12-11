class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
//         int n=nums.length;
//         int[] freq=new int[n+1];
//         for(int i=0;i<n;i++){
//             freq[nums[i]]++;
//         }
//         List<Integer>  miss=new ArrayList<>();
//          for(int i=1;i<=n;i++){
//             if(freq[i]==0)
//             miss.add(i);
//     }
//     return miss;
// }
// }
int mis=-1;
List<Integer>  miss=new ArrayList<>();
for(int i=0;i<nums.length;i++){
    int idx=Math.abs(nums[i])-1;
    if(nums[idx]>0)
    nums[idx]=-nums[idx];
}
for(int i=0;i<nums.length;i++){
    if(nums[i]>0){
mis=i+1;
miss.add(mis);
    }
}
return miss;
    }
}