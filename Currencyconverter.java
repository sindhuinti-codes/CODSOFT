import java.util.HashMap;
import java.util.Scanner;
public class Currencyconverter {
public static void showcurrencies(HashMap<String,Double>rates) {
	System.out.println("\n Supported Currencies:");
	for(String currency:rates.keySet()) {
		System.out.println("-"+currency);
	}
}
public static double convertcurrency(HashMap<String,Double>rates,String from,String to,double amount) {
		double usdamount=amount/rates.get(from);
		return usdamount*rates.get(to);
	}
public static void main(String[] args) {
Scanner sc =new Scanner(System.in);
HashMap<String,Double>rates=new HashMap<>();
rates.put("USD", 1.0);
rates.put("INR", 83.20);
rates.put("EUR", 0.92);
rates.put("GBP", 0.79);
rates.put("JPY", 155.45);
String choice="YES";
System.out.println("CURRENCY CONVERTER");
do {
	showcurrencies(rates);
	System.out.println("\n Enter Base Currency:");
	String from=sc.next().toUpperCase();
	if(!rates.containsKey(from)) {
		System.out.println("Invalid Base Currency!");
		continue;
	}
	System.out.println("Enter Target Currency:");
	String to=sc.next().toUpperCase();
	if(!rates.containsKey(to)) {
		System.out.println("Invalid Target Currency!");
		continue;
	}
	System.out.println("Enter Amount:");
	double amount=sc.nextDouble();
	if(amount<=0) {
		System.out.println("Invalid Amount!");
		continue;
	}
			double result=convertcurrency(rates,from,to,amount);
			System.out.printf("\n%.2f %s=%.2f %s%n",amount,from,result,to);
			System.out.println("\n Do You Want To Convert Again? (YES/NO)");
			choice=sc.next();
	}while(choice.equalsIgnoreCase("YES"));
System.out.println("\nThank you for using Currency Converter!");
sc.close();
}
}
