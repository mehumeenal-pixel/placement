
package zoho;


public class RemoveDuplicate 
{
     public void removeDuplicate()
   {
       
       String letter="aabccddd";
       char [] a=letter.toCharArray();
       char[] temp = new char[a.length];
       
       int index = 0;
       int count=0;

       for(int i=0;i<a.length;i++ )
       {
           temp[index]=a[i];
           for(int j=0;j<index;j++)
           {
           if(a[i] == temp[index])
           {
               count++;
              
           }
           else
           {
               System.out.println("error");
           }
           System.out.println(a[i]);
           }
            System.out.println(count);
       }  
       
   }
}
