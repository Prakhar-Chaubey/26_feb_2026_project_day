import java.util.Scanner;

class EmployeeSalary{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        //Take employee ID

        System.out.println("Enter the Employee ID : ");
        String ID = sc.nextLine();

        //Take basic salary

        System.out.println("Enter your basic salary : ");
        double basic = sc.nextDouble();
        double tax;
        double net;
        double HRA = (basic*20)/100;

        //Print HRA salary

        System.out.println(ID+", your HRA salary = "+HRA);
        double DA = (basic*10)/100;
        //Print DA salary

        System.out.println(ID+", your DA salary = "+DA);
        double gross = basic+HRA+DA;

        //Print gross salary

        System.out.println(ID+", your gross salary = "+gross);

        //Apply Tax Using if else condition

        if(gross>=50000){
            tax = (gross*20)/100;
        }

        else if(gross>=30000 && gross<50000){
            tax = (gross*10)/100;
        }
        else{
            tax = (gross*5)/100;
        }

        //Calculate net salary

        net = gross - tax;

        //Print net salary

        System.out.println(ID+", your net salary = "+net);

        //Print tax that apply on your basic salary

        System.out.println(ID+", your tax of the basic salary = "+tax);

    }
}