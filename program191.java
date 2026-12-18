import java.util.*;

class program189
{
    public static void Display()
    {
        int i = 0; 
        int j = 0;

        for(i = 1; i <= 4; i++)
        {
            for(j = 1; j <= 4; j++)
            {
                System.out.print("*\t");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) 
    {
        Scanner sobj = new Scanner(System.in);
        int iValue = 0;         //user kdun input ghenya sathi vcha variable

        //System.out.println("Enter the number of elements : ");
        //iValue = sobj.nextInt();    //user kadun input ala

        Display();    //function cha call mhnun varti ststic lihila
    }
}