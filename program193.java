/*
    iRow = 4
    iCol = 4
    
    1   2   3   4
    1   2   3   4
    1   2   3   4
    1   2   3   4
*/
import java.util.*;

class program193
{
    public static void Display(int iRow, int iCol)
    {
        int i = 0; 
        int j = 0;

        for(i = 1; i <= iRow; i++)
        {
            for(j = 1; j <= iCol; j++)
            {
                System.out.print(j+"\t");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) 
    {
        Scanner sobj = new Scanner(System.in);
        int iValue1 = 0, iValue2 = 0;         //user kdun input ghenya sathi vcha variable

        System.out.println("Enter number of rows : ");
        iValue1 = sobj.nextInt();   //input ghyayla

        System.out.println("Enter number of columns : ");
        iValue2 = sobj.nextInt();   //input ghyayla

        Display(iValue1, iValue2);    //function cha call mhnun varti ststic lihila
    }
}