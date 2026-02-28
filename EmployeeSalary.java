import java.util.Scanner;

class EmloyeeSalary
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter employee ID:");
        int a = sc.nextInt();

        System.out.println("Enter employee basic Salary :");
        int b = sc.nextInt();

        System.out.print("Salary of HRA :");
        float HRA = (b*(20/100f));
        System.out.println(HRA);

        System.out.print("Salary of DA :");
        float DA = (b*(10/100f));
        System.out.println(DA);

        System.out.print("Gross Salary is :");
        float GS = (b+HRA+DA);
        System.out.println(GS);

        float t1 = (HRA*(20/100f));
        float t2 = (DA*(20/100f));

        float t3 = (HRA*(10/100f));
        float t4 = (DA*(10/100f));

        float t5 = (HRA*(5/100f));
        float t6 = (DA*(5/100f));

        float NS = GS + (t1+t2+t3+t4+t5+t6);
        if(GS>=50000)
        {
            System.out.print("20% tex will given by HRA :");
            System.out.println(t1);
            System.out.print("20% tex will given by DA :");
            System.out.println(t2);
        }

        else if(GS>=30000 && GS<50000) 
        {
            System.out.println("10% tex will given by HRA :");
            System.out.println(t3);
            System.out.println("10% tex will given by DA :");
            System.out.println(t4);
        }

        else if(GS<30000)
        {
            System.out.println("5% tex will given by HRA :"); 
             System.out.println(t5);
            System.out.println("5% tex will given by DA :");
            System.out.println(t6);
        }

        System.out.println("Net Salary is :");
        System.out.println(NS);
    }
}