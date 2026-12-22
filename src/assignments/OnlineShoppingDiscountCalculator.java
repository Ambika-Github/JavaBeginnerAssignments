package assignments;
import java.util.Scanner;
public class OnlineShoppingDiscountCalculator {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
System.out.println("Enter purchase amount:-");
		 double amount=sc.nextDouble();
		 double discount=calculateDiscount(amount);
		 
		 double finalAmount=calculateFinalAmount(amount,discount);
	     displayBill( amount,  discount,  finalAmount);
		 

	}
	private static double calculateDiscount(double amount)
	{
		double discount=0;
		 if(amount>=1000 && amount<=4999.99)
		{
			discount=(amount*5/100);
			return discount;
		}
		else if(amount>=5000 && amount<=9999.99)
		{
			discount=(amount*10/100);
			return discount;
		}
		else if(amount>=10000)
		{
			discount=(amount*20/100);
			return discount;
		}
		return discount;
	}
	
	private static double calculateFinalAmount(double amount, double discount) {
		double finalAmount=amount-discount;
		return finalAmount;
	}
	private static void displayBill(double amount, double discount, double finalAmount)
	{
		System.out.println("Purchase amount:-"+ amount);
		System.out.println("Discount amount:-" +discount);
		System.out.println("Final payable amount:-"+ finalAmount);
	}
}  



//Enter purchase amount:-
//5000
//Purchase amount:-5000.0
//Discount amount:-500.0
//Final payable amount:-4500.0