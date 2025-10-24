// package set3trainging;

public class LargestNumber {
    public static void main(String[] args) {
        StringBuilder str=new StringBuilder();
        int [] nums={700000000,500000000};
        for(int i=0;i<nums.length-1;i+=2)
        {
            String st1=nums[i]+""+nums[i+1],st2=nums[i+1]+""+nums[i];
            if(Integer.valueOf(st1)>Integer.valueOf(st2))
            {
                str=str.append(st1);
                System.out.println(str+"    1");
            }
            else{
                str=str.insert(0, st2);
                System.out.println(str+"    2");
            }
        }
        if(nums.length>2)
        {
            String st1=str+""+nums[nums.length-1],st2=nums[nums.length-1]+""+str;
                if(Integer.valueOf(st1)>Integer.valueOf(st2))
                {
                    str=str.append(nums[nums.length-1]);
                    System.out.println(str+"    1");
                }
                else{
                    str=str.insert(0, nums[nums.length-1]);
                    System.out.println(str+"    2");
                }
        }
        
        System.out.println(str);
    }
}
