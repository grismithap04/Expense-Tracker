import java.io.*;
import java.util.*;
abstract class finance{
	public double balance;
	abstract public void expense();
	abstract public void deposit();
	abstract public void showBalance();
	abstract public void tracker();
}
class ExpenseTracker extends finance{
	int[] cat={0,0,0,0,0,0};
	double amt;
	char category;
	Scanner s=new Scanner(System.in);
	
	public void deposit(){
		System.out.println("Enter the amount of money you want to deposit: ");
		amt=s.nextDouble();
		balance+=amt;
		System.out.println("Current amount in your vault: "+balance);
	}

	public void balance(){
		System.out.println("Current amount in your vault: "+balance);
	}

	public void expense(){
		System.out.println("Enter the category of expense: ");
		System.out.println("		Food (f) ");
		System.out.println("		Travel (t) ");
		System.out.println("		Snacks (s) ");
		System.out.println("		Education (e) ");
		System.out.println("		Shopping (p) ");
		System.out.println("		Bills (b) ");
		category=s.next().charAt(0);

		if(category=='f'){
			cat[0]+=1;
			System.out.println("Enter the amount you spent on your food: ");
			amt=s.nextDouble();
			balance-=amt;
			System.out.println("Current amount in your vault: "+balance);
		}
				
		else if(category=='t'){
			cat[1]+=1;
			System.out.println("Enter the amount you spent on your travel: ");
			amt=s.nextDouble();
			balance-=amt;
			System.out.println("Current amount in your vault: "+balance);
		}

		else if(category=='s'){
			cat[2]+=1;
			System.out.println("Enter the amount you spent on your snacks: ");
			amt=s.nextDouble();
			balance-=amt;
			System.out.println("Current amount in your vault: "+balance);
		}
				
		else if(category=='e'){
			cat[3]+=1;
			System.out.println("Enter the amount you spent on your education: ");
			amt=s.nextDouble();
			balance-=amt;
			System.out.println("Current amount in your vault: "+balance);
		}

		else if(category=='p'){
			cat[4]+=1;
			System.out.println("Enter the amount you spent on shopping: ");
			amt=s.nextDouble();
			balance-=amt;
			System.out.println("Current amount in your vault: "+balance);
		}

		else{
			cat[5]+=1;
			System.out.println("Enter the amount you spent on bills: ");
			amt=s.nextDouble();
			balance-=amt;
			System.out.println("Current amount in your vault: "+balance);
		}
	}

	public void tracker() {
    		String[] types = {"FOOD", "TRAVEL", "SNACKS", "EDUCATION", "SHOPPING", "BILLS"};
    		int max=0, min=0;
    		for (int i = 1; i < 6; i++) {
        		if (cat[i] > cat[max]) max=i;
        		if (cat[i] < cat[min]) min=i;
    		}
		System.out.println("And your MOST spent category is: " + types[max]);
    		System.out.println("And your LEAST spent category is: " +types[min]);
	}
}

class User{
	public static void main(String args[]){
		ExpenseTracker obj=new ExpenseTracker();
		int choice;

		String name;
		Scanner s=new Scanner(System.in);
		System.out.println("Welcome to Expense Tracker :) \n");
		System.out.println("Your Name: ");
		name=s.nextLine();
		System.out.println("Initial Balance in your account: ");
		obj.balance=s.nextDouble();

		do{
		System.out.println("\n\nDo you want to deposit? Track your expenses? View your balance? Spot your expense loop? \n You are in the right place!\n" );
		System.out.println("		1. Stash the Cash ");
		System.out.println("		2. Peek into Your Vault  ");
		System.out.println("		3. Log the Culprit Expense  ");
		System.out.println("		4. Sherlock Your Spending Habits \n");
		System.out.print("\nAnd what do you want to do?");
		choice=s.nextInt();

			switch(choice)
			{
				case 1:  obj.deposit(); break;
				case 2: obj.showBalance(); break;
				case 3: obj.expense(); break;
				case 4: obj.tracker(); break;
			}
		}
		while(choice>=1&&choice<=4);
		System.out.println("\nThank You for using Expense Tracker\nDo visit us again!\n");
	}
}

//can also integrate JDBC to store track the expenses in a tabular format for more efficient user experience