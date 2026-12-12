import java.util.*;
class Student {
    String usn, name, branch;
    double cgpa;
    Student(String usn, String name, String branch, double cgpa) {
        this.usn = usn;
        this.name = name;
        this.branch = branch;
        this.cgpa = cgpa;
    }
    
    @Override
    public String toString() {
        return usn + " " + name + " " + branch + " " + cgpa;
    }
}

public class lab9b {
   public static void main(String[] args) {
    ArrayList<Student> list = new ArrayList<>();
    HashMap<String, Student> map = new HashMap<>(); // key = USN
    Scanner sc = new Scanner(System.in);
    int ch;
    System.out.println("1.Register 2.Search 3.Remove 4.Display 5.Exit");
    do {
        System.out.print("\nEnter choice: ");
        ch = sc.nextInt();
        switch (ch) {
            case 1:
                System.out.print("Enter USN Name Branch CGPA: ");
                String usn = sc.next(), name = sc.next(), branch = sc.next();
                double cgpa = sc.nextDouble();
                Student s = new Student(usn, name, branch, cgpa);
                if (map.containsKey(s.usn))
                    System.out.println("USN already registered.");
                else {
                    list.add(s);
                    map.put(s.usn, s);
                    System.out.println("Student registered.");
                }
                break;
            case 2:
                System.out.print("Enter USN: ");
                Student f = map.get(sc.next());
                if (f != null)
                    System.out.println("Found: " + f);
                else
                    System.out.println("Student not found.");
                break;
            case 3:
                System.out.print("Enter USN: ");
                Student r = map.remove(sc.next());
                if (r != null) {
                    list.remove(r);
                    System.out.println("Student removed.");
                } else
                    System.out.println("Student not found.");
                break;
            case 4:
                if (list.isEmpty())
                    System.out.println("No students registered.");
                Iterator<Student> it = list.iterator();
                while (it.hasNext())
                    System.out.println(it.next());
                break;
        }
    } while (ch != 5);


    System.out.println("");
 }
}