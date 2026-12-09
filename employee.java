import java.util.*;

class employee
{

public static void main(String args[])
{

Scanner sc=new Scanner(System.in);
int salary,hra,da,total;
String Name;


System.out.println("\nemployee name=");
Name=sc.next(); 
System.out.println("enter salary");
salary=sc.nextInt();

hra=salary*15/100;
da=salary*10/100;

System.out.println("\nhra="+hra);
System.out.println("\nda="+da);

total=salary+hra+da;

System.out.println("total="+total);

System.out.println("Ename\tSalary\tHRA\tda");
System.out.println(Name+"\t"+salary+"\t"+hra+"\t"+da);


}

}
