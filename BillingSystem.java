package demo;
import java.util.Scanner;

public class BillingSystem {
public static void main(String[] args) {
	Scanner sc= new Scanner(System.in);
while(true) {
	System.out.println("Choose your product");
	System.out.println("1. Onion -> 1kg 50.RS");
	System.out.println("2. Tomatto -> 1kg 80.RS");
	System.out.println("3. Mango -> 1kg 120.RS");
	System.out.println("4. Exit");
	
	int select = sc.nextInt();
	
	switch(select) {
	case 1:System.out.println("How many Grams want you:");
	float kg1=sc.nextFloat();
	float rate1=20;
	float f1=kg1/rate1;
	System.out.println("Your purchasing Onion Rate: "+f1+" RS");
	break;
	
	case 2:System.out.println("How many Grams want you:");
	double kg2=sc.nextFloat();
	double rate2=12.5;
	double f2=kg2/rate2;
	System.out.println("Your purchasing Tomatto Rate: "+f2+" RS");
//	System.out.println("Do you want purchase more items:?");
//	switch(select) {
//	case 1:System.out.println("1. Yes");
//	break;
//	case 2:System.out.println("2. No");
//	break;
//	}
//	break;
	
	case 3:System.out.println("How many Grams want you:");
	double kg3=sc.nextFloat();
	double rate3=8.3333;
	float f3=(float) (kg3/rate3);
	System.out.println("Your purchasing Mango Rate: "+f3+" RS");
	break;
	
	case 4:System.out.println("Exit");
	System.out.println("Thankyou.... Visit Again....");

	System.exit(0);
	default:System.out.println("Invalid input:Please select Valid input:");
		break;
	
	}
}
	
}
}
