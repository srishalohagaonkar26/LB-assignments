/*
iRow = 4
iCol =4

Output : 
a   a   a   a
b   b   b   b
c   c   c   c
d   d   d   d

*/

import java.util.*;

class Pattern
{
    public void Display(int iRow, int iCol)
    {
        int i = 0, j = 0;
        char ch = '\0';

        for(i = 1 ; i <= iRow; i++)
        {
            for(j = 1, ch = 'a'; j <= iCol; j++)
            {
                System.out.print(ch+"\t");
                ch++;
            
            }
            System.out.println();
        }
    }
}

class program204
{
    public static void main(String[] A) 
    {
        Scanner sobj = new Scanner(System.in);
        int iValue1 = 0;
        int iValue2 = 0;

        System.out.println("Enter no of rows : ");
        iValue1 = sobj.nextInt();

        System.out.println("Enter no of columns : ");
        iValue2 = sobj.nextInt();

        Pattern pobj = new Pattern();
        pobj.Display(iValue1, iValue2);
    }
}