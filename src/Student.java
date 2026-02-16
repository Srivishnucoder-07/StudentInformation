
import java.util.ArrayList;
import java.util.Scanner;

public class Student {

    private String name;
    private int age;
    private double grade;
    private String studentId;
    private long contact;

    // Getter & Setter
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if(age > 0)
            this.age = age;
        else
            System.out.println("Invalid age!");
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade)
    {
    	if(grade >= 0 && grade <= 100)
        this.grade = grade;
    else
        System.out.println("Invalid grade!");
    }

    public String getStudentId() {
        return studentId;
    }
   
   
    
    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public long getContact() {
        return contact;
    }

    public void setContact(long contact) {
        this.contact = contact;
    }
    
    public boolean isValid() 
    {
        if(age <= 0) return false;
        if(grade < 0 || grade > 100) return false;
        if(name == null || name.trim().isEmpty()) return false;
        if(studentId == null || studentId.trim().isEmpty()) return false;
        return true;
    }
        public void displayInfo() 
        {
            System.out.printf("%-10s %-15s %-5d %-7.2f %-12d\n",
                    studentId, name, age, grade, contact);
        }

    public static void main(String[] args) {
    	// Student s = new Student();
    	Scanner sc = new Scanner(System.in);
        ArrayList<Student> std=new ArrayList<>(); 
        
        while(true) {
            System.out.println("\n1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Search Student by Name");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
                        
            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Enter numbers only.");
                sc.nextLine();
                continue;
            }
            int choice = sc.nextInt();
            sc.nextLine();

            
            switch(choice)
            {
              case 1:  
            	  Student s = new Student();
              
            	  
                  System.out.println("Enter the name:");
                  String name=sc.nextLine();
                  
                  System.out.println("Enter the Age:");
                  
                  if(!sc.hasNextInt()){
                	    System.out.println("Invalid age input!");
                	    sc.nextLine();
                	    break;
                	}
                	int age = sc.nextInt();

                  System.out.println("Enter the Grade:");
                  
                  if(!sc.hasNextDouble()){
                	    System.out.println("Invalid grade input!");
                	    sc.nextLine();
                	    break;
                	}
                	double grade = sc.nextDouble();


                  
                  sc.nextLine();
                  
                  System.out.println("Enter the StudentId");
                  String studentId=sc.nextLine();
                  
                  System.out.println("Enter the Contact");
                  if(!sc.hasNextLong()){
                	    System.out.println("Invalid contact input!");
                	    sc.nextLine();
                	    break;
                	}
                	long contact = sc.nextLong();

                  
                  sc.nextLine();

                  s.setName(name);
                  s.setAge(age);
                  s.setGrade(grade);
                  s.setStudentId(studentId);
                  s.setContact(contact);

                  if(!s.isValid()) {
                      System.out.println("Student not added! Invalid data.");
                      break;
                  }

                  std.add(s);
                  System.out.println("Student Added Successfully!");

            
              case 2:
            	    if (std.isEmpty()) {
            	        System.out.println("No students found!");
            	    } else {
            	        System.out.printf("%-10s %-15s %-5s %-7s %-12s\n",
            	                "ID", "Name", "Age", "Grade", "Contact");
            	        System.out.println("-------------------------------------------------------");

            	        for (Student st : std) {
            	            st.displayInfo();
            	        }
            	    }
            	    break;


              case 3:
            	    System.out.print("Enter Student ID to search: ");
            	    String id = sc.nextLine();

            	    boolean found = false;

            	    for (Student st : std) {
            	        if (st.getStudentId().equalsIgnoreCase(id)) {

            	            // header
            	            System.out.printf("%-10s %-15s %-5s %-7s %-12s\n",
            	                    "ID", "Name", "Age", "Grade", "Contact");
            	            System.out.println("-------------------------------------------------------");

            	            st.displayInfo();
            	            found = true;
            	            break;
            	        }
            	    }

            	    if (!found)
            	        System.out.println("Student not found!");

            	    break;

              case 4:
            	    System.out.print("Enter Student ID to update: ");
            	    String uid = sc.nextLine();

            	    boolean updated = false;

            	    for (Student st : std) {
            	        if (st.getStudentId().equalsIgnoreCase(uid)) {

            	            System.out.print("New Name: ");
            	            st.setName(sc.nextLine());

            	            System.out.print("New Age: ");
            	            st.setAge(sc.nextInt());
            	            

            	            System.out.print("New Grade: ");
            	            st.setGrade(sc.nextDouble());
            	            sc.nextLine();

            	            System.out.print("New Contact: ");
            	            st.setContact(sc.nextLong());
            	            sc.nextLine();

            	            System.out.println("Student Updated Successfully!");
            	            updated = true;
            	            break;
            	        }
            	    }

            	    if (!updated)
            	        System.out.println("Student not found!");
            	    break;
              case 5:
            	    System.out.print("Enter Student ID to delete: ");
            	    String did = sc.nextLine();

            	    boolean deleted = false;

            	    for (int i = 0; i < std.size(); i++) {
            	        if (std.get(i).getStudentId().equalsIgnoreCase(did)) {
            	            std.remove(i);
            	            deleted = true;
            	            System.out.println("Student deleted successfully!");
            	            break;
            	        }
            	    }

            	    if (!deleted)
            	        System.out.println("Student not found!");
            	    break;
              case 6:
            	    System.out.print("Enter Name to search: ");
            	    String sname = sc.nextLine();

            	    boolean nameFound = false;

            	    for (Student st : std) {
            	        if (st.getName().equalsIgnoreCase(sname)) {

            	            if (!nameFound) {
            	                // print header only once
            	                System.out.printf("%-10s %-15s %-5s %-7s %-12s\n",
            	                        "ID", "Name", "Age", "Grade", "Contact");
            	                System.out.println("-------------------------------------------------------");
            	            }

            	            st.displayInfo();
            	            nameFound = true;
            	        }
            	    }

            	    if (!nameFound)
            	        System.out.println("Student not found!");

            	    break;


              case 7:
                  System.out.println("Thank you!");
                  sc.close();
                  System.exit(0);

              default:
                  System.out.println("Invalid choice!");
                  
              
          }
      }
  }
            	  
   
}

	