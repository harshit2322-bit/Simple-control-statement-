import java.util.Scanner;

public class bank{


public static void main(String[] arg ){

System.out.println("                              Welcome to Harshit private bank limited                                                                                      ");


int k=0;
int balance = 1000; 

Scanner sc= new Scanner(System.in);

do{
System.out.println("Enter the option");
System.out.println("1)check balance");
System.out.println("2)deposit");
System.out.println("3)withdrawl");
System.out.println("4)exit");



int w = sc.nextInt();

	if(w==1){
System.out.println("Your balance is :"+balance);

}
	else if(w==2){
System.out.println("Enter the amount to be deposit:");
int x= sc.nextInt();
balance=balance+x;
System.out.println("Total amount is:"+balance);
}
	else if(w==3){
System.out.println("Enter the amount to be withdrawl:");
int y = sc.nextInt();
balance=balance-y;
System.out.println("Remaining amount left is:"+balance);
}
	else if(w==4){
System.out.println("Thank You Sir");
break;
}

}

while(k<4);




}
}