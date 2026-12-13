// Input : 7
//Output : A    2   C   4   E   6   G 
//iCnt        1   2   3   4   5   6   7

import java.util.*;

class program184
{
    public static void Display(int iNo)
    {
        int iCnt = 0;
        char ch = '\0';

        for(iCnt = 1, ch = 'A'; iCnt <= iNo ; iCnt++ , ch++)
        {
            if (iCnt % 2 == 0) 
            {
                System.out.println(iCnt);
            }
            else
            {
                System.out.println(ch + "\t");
            }
        }
        System.out.println();
    }
    public static void main(String[] args) 
    {
        Scanner sobj = new Scanner(System.in);
        int iValue = 0;         //user kdun input ghenya sathi vcha variable

        System.out.println("Enter the number of elements : ");
        iValue = sobj.nextInt();    //user kadun input ala

        Display(iValue);    //function cha call mhnun varti ststic lihila
    }
}