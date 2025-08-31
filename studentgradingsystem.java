import java.util.*;

class Student{
	String name;
	String id;
	Map<String, Integer> map;
	Student(String id , String name){
		this.id=id;
		this.name=name;
		this.map=new HashMap<>();
	}
	
	void addMark(String sub , int mark){
		map.put(sub , mark);
	}
	public double getAverage() {
		if(map.isEmpty()) return 0;
		int total=0;
		 for (int score : map.values()) total += score;
	        return total / (double) map.size();
	        
	}
	public String getGrade() {
		double avg = getAverage();
		 if (avg >= 90) return "A";
	        else if (avg >= 80) return "B";
	        else if (avg >= 70) return "C";
	        else if (avg >= 60) return "D";
	        else return "F";
	}
	String getId() {
		return id;
	}
	String getName() {
		return name;
	}
	void printReport() {
		System.out.println("ID: "+id+" , Name: "+name);
		for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println("  " + entry.getKey() + ": " + entry.getValue());
        }
        System.out.printf("Average: %.2f, Grade: %s\n", getAverage(), getGrade());
	}
	
	
}
class StudentManager{
	private int id=1000;
	Map<String, Student> students = new HashMap<>();
	public String generateId() {
		return "STU "+(++id);
	}
	
	public void addStudent(Student s) {
        students.put(s.getId(), s);
    }
	
	public Student getStudentById(String searchId) {
	    return students.get(searchId); 
	}
	
	
	public void showAllReports() {
		for(Student student : students.values()) {
			student.printReport();
			System.out.println("-----------");
		}
	}
	
	public void showGradeDistribution() {
		Map<String , Integer>dist = new HashMap<>();
		for(Student student: students.values()) {
			String grade = student.getGrade();
			dist.put(grade, dist.getOrDefault(grade, 0) + 1);
		}
		 System.out.println("Grade Distribution:");
	        for (String grade : dist.keySet()) {
	            System.out.println("Grade " + grade + ": " + dist.get(grade));
	        }
	}
}

public class studentgradingsystem {
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		StudentManager manager = new StudentManager();
		
		while(true) {
			
			System.out.println("1. Add Students");
			System.out.println("2. View All Students");
			System.out.println("3. Search by Id");
			System.out.println("4. Grade Distribution");
			System.out.println("5. Exit");
			int userInp=sc.nextInt();
			
			switch(userInp) 
			{
			case 1:
			    sc.nextLine(); 
			    String id = manager.generateId();
			    System.out.println("Enter Student's Name: ");
			    String name = sc.nextLine();

			    Student student = new Student(id, name);
			    System.out.println("Enter number of Subjects: ");
			    int n = sc.nextInt();
			    sc.nextLine(); 

			    for (int i = 0; i < n; i++) {
			        System.out.println("Enter Subject name: ");
			        String sub = sc.nextLine();

			        System.out.println("Enter marks obtained: ");
			        int score = sc.nextInt();
			        sc.nextLine(); 

			        student.addMark(sub, score);
			    }
			    manager.addStudent(student);
			    System.out.println("Student added with ID: " + id);
			    break;
					
				case 2:
					manager.showAllReports();
					break;
				
				case 3:
				    sc.nextLine(); 
				    System.out.println("Enter Student ID: ");
				    String searchId = sc.nextLine();

				    Student found = manager.getStudentById(searchId);
				    if (found != null) {
				        found.printReport();
				    } else {
				        System.out.println("Student not found.");
				    }
				    break;
                    
				case 4:
				    manager.showGradeDistribution();
				    break;
					
				case 5:
					System.out.println("Exitting....");
					return;
					
				default:
					System.out.println("Invalid choice");
			}
			
			
		}
		
		
	}

}
