
package zoho;

public class Zoho {

    public static void main(String[] args) 
    {
       //* RemoveDuplicate rd=new RemoveDuplicate();
       // rd.removeDuplicate();
        
      //* Zoho z = new Zoho();
      //*  z.findCount();
        countDuplicate cd=new countDuplicate();
        cd.removeDuplicate();
        
       //* reverseString rs=new reverseString();
       //* rs.reverse();
                
       
    }
    
    public void findCount()
    {
        String word = "aabccddd";
        char[] iArr = word.toCharArray();
        char[] ot = new char[iArr.length];
        int[] oc = new int[iArr.length];
        
        for(int i=0; i<iArr.length; i++)
        {
            boolean toBeContinued = false;
            
            for(char c : ot)
            {
                if(iArr[i] == c)
                {
                    toBeContinued = true;
                    break;
                }
            }
            
            if(toBeContinued)
            {
                continue;
            }
            
            int count = 0;
            for(int j=0; j<iArr.length; j++)
            {
                if(iArr[i] == iArr[j])
                {
                    count++;
                }
            }
            
            ot[i] = iArr[i];
            oc[i] = count;
        }
        
        for(int i=0; i<ot.length; i++)
        {
            if(oc[i] > 1) 
            {
                System.out.print(ot[i] + "" + oc[i]);
            } else if(oc[i] == 1)
            {
                System.out.print(ot[i]);    
            } 
        }
    }
}
