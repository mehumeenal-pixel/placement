package zoho;


public class countDuplicate 
{
    public void removeDuplicate()
    {
        char a[]={'a','a','b','c','c','c','d'};
        
        for(int i=0;i<a.length;i++)
        {
            int c=1;
            int j;
            
            for(j=0;j<i;j++)
            {
                if(a[i]==a[j])
                {
                    break;
                }
            }
            if(j<i)
            {
                continue;
            }
            
            for(int k=i+1;k<a.length;k++)
            {
                if(a[i] == a[k])
                {
                    c++;
                }
            }
            
            System.out.println(a[i]+"-"+c);
        }       
    }
}
    
    

