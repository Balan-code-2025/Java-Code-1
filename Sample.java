import java.util.*;
class Sample
{
public static void main(String[] args)
{
Scanner scn = new Scanner(System.in);

System.out.print("Enter your Age : ");
int age = scn.nextInt();

if (age>=18)
{
    System.out.println("You are eligible to Voting !");
}
else
{
    System.out.println("You are not eligible for voting");
}
}
}