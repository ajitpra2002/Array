import java.util.Arrays;

public class revision { 
	public static void main(String[] args) {
		int arr[]= {5,90,100,20};
		int sum[]=new int[arr.length];
		int maxnum[]=new int[arr.length];
		int max=0;
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr.length;j++)
			{
				if(i!=j)
				{
					sum[j]=arr[i]+arr[j];
				}
				if(max<sum[j])
				{
					max=sum[j];
				}
			}
			maxnum[i]=max;
		}
		int max1=0;
		for(int i=0;i<maxnum.length-1;i++)
		{
			if(max1<maxnum[i])
			{
				max1=maxnum[i];
			}
			
		}
		System.out.println(max1);
		//System.out.println(Arrays.toString(maxnum));
	}
	
	
}
 