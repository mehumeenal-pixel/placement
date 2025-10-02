
package zoho;

import java.util.Scanner;


public class FindUniqueElement 
{
    public int getUniqueElement()
    {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the array length:");
    int length=sc.nextInt();
    
    int arr[]=new int[length];
    
    for(int i=0;i<=arr.length;i++)
    {
        System.out.println("Enter the array elements:");
        arr[i]=sc.nextInt();
    }
    
    for(int i=0;i<=arr.length;i++)
    {
        int count=0;
        
        for(int j=0;j<=arr.length;j++)
        {
            if(arr[i]==arr[j])
            {
                count ++;
            }
        }
        if(count==1)
        {
            return arr[i];
        }
    }
        return 0;
  
    }
    
}
