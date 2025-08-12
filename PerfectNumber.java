//java program to find whether the number is perfect Number
package CSE;

import java.util.Scanner;

public class PerfectNumber {
	public static void main(String[] args){
		int n,sum=0;
		Scanner sc= new Scanner(System.in);
		n=sc.nextInt();
		for(int i=1;i<n;i++)
		{
			if(n%i==0)
			{
				sum=sum+i;
			}
		}
		if(n==sum)
		{
			System.out.println("Perfect Number");
		}
	}
}
