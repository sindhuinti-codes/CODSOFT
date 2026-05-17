import java.util.Scanner;
public class Studentgradecalculator {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int subjects;
		int marks;
		int totalmarks=0;
		double averagepercentage;
		char grade;
		System.out.println("STUDENT GRADE CALCULATOR");
		System.out.println("\nEnter number of subjects:");
		subjects=sc.nextInt();
		for(int i=1;i<=subjects;i++) {
			System.out.println("Enter marks for subjects"+i+"(out of 100):");
			marks=sc.nextInt();
			if(marks<0||marks>100) {
				System.out.println("Invalid marks!please enter marks between 0 and 100.");
				i--;
				continue;
			}
			totalmarks+=marks;
		}
		averagepercentage=(double)totalmarks/subjects;
		if(averagepercentage>=90)
		{grade='A';
	}
		else if(averagepercentage>=75)
		{grade='B';
	}
		else if(averagepercentage>=60)
		{grade='C';
	}
		else if(averagepercentage>=40)
		{grade='D';
	}
		else
		{
			grade='F';
		}
		System.out.println("\nTotal Marks :" +totalmarks);
		System.out.println("\nAverage Percentage:%.2f%%\n"+averagepercentage);
		System.out.println("\nGrade:"+grade);
		sc.close();

	}

}
