/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package zoho;

/**
 *
 * @author my
 */
public class DuplicateCount {
    
    public static void main(String[] args) {
        
        char ch[]={'a','a','b','c','c','c','d'};
        char[] newArr = new char[ch.length];
        int[] countArr = new int[ch.length];
        int lastValAdded = 0;
        boolean isDuplicateAvail = false;
        
        for(int i=0;i<ch.length; i++)
        {
            for(int j=0; j<ch.length; j++)
            {
                if(ch[i] == newArr[j])
                {
                    countArr[j]++;
                    isDuplicateAvail = true;
                }
            }
            
            if(!isDuplicateAvail)
            {
                newArr[lastValAdded] = ch[i];
                countArr[lastValAdded] = 1;
                lastValAdded++;
                isDuplicateAvail = false;
            }
        }
        
        for(int i=0;i<newArr.length; i++)
        {
            System.out.print(newArr[i] + " - " + countArr[i] + ", ");
        }
    }
}
