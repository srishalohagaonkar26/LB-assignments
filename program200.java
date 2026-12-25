/*
    iRow = 4
    iCol = 4

   $    $   $   $
   #    #   #   #
   $    $   $   $
   #    #   #   #

*/

import java.util.*;

class Pattren
{
    public void Display(int iRow, int iCol)
    {
        int i = 0, j = 0;

        for(i = 0; i <= iRow ; i++)
        {
            
                if ((i % 2) == 0)
                {
                    for(j = 1; j <= iCol ; j++);
                    {
                        System.out.println("#\t");
                    }
                }
                else
                {
                    for(j = 1; j <= iCol ; j++);
                    {
                        System.out.println("$\t");
                    }  
                }
            
            System.out.println();
        }
    }
}
class program200
{
    public static void main(String[] args) 
    {
        Scanner sobj = new Scanner(System.in);
        int iValue1 = 0; int iValue2 = 0;

        System.out.println("Enter no of rows : ");
        iValue1 = sobj.nextInt();

        System.out.println("Enter no of columns : ");
        iValue2 = sobj.nextInt();

        Pattren pobj = new Pattren();

        pobj.Display(iValue1, iValue2);
    }
}