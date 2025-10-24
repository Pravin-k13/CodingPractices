// package set3trainging;
class PartitionArraypivot{
    public static void main(String[] args) {
        int[] nums={9,12,5,10,14,3,10};
        int[] arr=new int[nums.length];
        int pi=10,index=0;
        for(int i=0;i<nums.length;i++)
        {
            if(pi>nums[i]) 
            {
                arr[index]=nums[i];
                index++;
            }
        }
        for(int i=0;i<nums.length;i++)
        {
            if(pi==nums[i]) 
            {
                arr[index]=nums[i];
                index++;
            }
        }
        for(int i=0;i<nums.length;i++)
        {
            if(pi<nums[i]) 
            {
                arr[index]=nums[i];
                index++;
            }
        }
        for(int i=0;i<nums.length;i++)
        {
            System.out.print(arr[i]+" ");
        }
    }
}