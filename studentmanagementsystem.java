import java.util.ArrayList;
import java.util.Scanner;
 class Student {
		private int rollno;
		private String name;
	    private String grade;
	    public Student(int rollno,String name,String grade) {
	    	this.rollno=rollno;
	    	this.name=name;
	    	this.grade=grade;
	    	
	    }
	    public int getrollno() {
	    	return rollno;
	    }
	    public void displaystudent() {
	    	System.out.println("Roll Number:"+rollno);
	    	System.out.println("Name:"+name);
	    	System.out.println("Grade:"+grade);
	    }
	}
class studentmanagementsystem {
	    	public static void main(String[] args)
	    	{
	    		Scanner sc=new Scanner(System.in);
	    		ArrayList<Student>students=new ArrayList<>();
	    		int choice;
	    		do {
	    			System.out.println("1.Add Students");
	    			System.out.println("2.View All Students");
	    			System.out.println("3.Search Students");
	    			System.out.println("4.Remove Student");
	    			System.out.println("5.Exit");
	    			System.out.println("Enter Your Choice:");
	    			choice=sc.nextInt();
	    			switch(choice) {
	    			case 1:
	    				System.out.println("Enter Roll Number:");
	    				int rollno=sc.nextInt();
	    				sc.nextLine();
	    				System.out.println("Enter Student Name:");
	    				String name=sc.nextLine();
	    				System.out.println("Enter Student Grade:");
	    				String grade=sc.nextLine();
	    				Boolean exists=false;
	    				for(Student s:students) {
	    					if(s.getrollno()==rollno) {
	    						exists=true;
	    						break;
	    					}
	    				}
	    if(exists) {
	    	System.out.println("Student with this Roll NUmber already exists!");
	    	
	    }else
	    {
	    	students.add(new Student(rollno,name,grade));
	    	System.out.println("Student Added successfully!");
	    }
	    break;
	    			case 2:
	    				if(students.isEmpty()) {
	    					System.out.println("No Students Found!");
	    				}else {
	    					System.out.println("\nStudent Records:");
	    					for(Student s:students) {
	    						s.displaystudent();
	    					}
	    				}
	    				break;
	    			case 3:
	    				System.out.println("Enter Roll Number to Search:");
	    				int searchRoll=sc.nextInt();
	    				boolean found=false;
	    				for(Student s:students) {
	    					if(s.getrollno()==searchRoll) {
	    						System.out.println("\nStudent Found:");
	    						s.displaystudent();
	    						found=true;
	    						break;
	    					}
	    				}
	    				if(!found) {
	    					System.out.println("Student Not Found!");
	    				}
	    				break;
	    			case 4:
	    				System.out.println("Enter Roll Number to Remove:");
	    				int removeroll=sc.nextInt();
	    				Student studenttoremove=null;
	    				for(Student s:students) {
	    					if(s.getrollno()==removeroll) {
	    						 studenttoremove=s;
	    						break;
	    					}
	    				}
	    				if( studenttoremove!=null) {
	    					students.remove( studenttoremove);
	    					System.out.println("Student Removed Successfully");
	    					
	    				}else
	    				{
	    					System.out.println("Student Not Found!");
	    					break;
	    				}
	    			case 5:
	    				System.out.println("Existing Program...");
	    				break;
	    				default:
	    				System.out.println("Invalid choice!please Try Again.");
	    			}
	    			
	    		}while(choice!=5);
	    		sc.close();
	    	}
	    
		

	}
