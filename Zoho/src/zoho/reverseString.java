
package zoho;


public class reverseString 
{
    public void reverse()
    {
        String name="madhav";
        
        char ar[]=name.toCharArray();
        
        for(int i=ar.length-1;i>=0;i--)
        {
            System.out.print(ar[i]);
        }
         System.out.println();
    }
    
    
}
