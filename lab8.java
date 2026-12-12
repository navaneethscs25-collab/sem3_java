import java.util.Scanner;

enum Result { PASS, FAIL, ABSENT }

class Student {
    String usn, name;
    Integer marks; 
    Result status;
    
    Student(String usn, String name, int m) {
        this.usn = usn;
        this.name = name;
        marks = m; 
        int value = marks;
        if (value == -1)
            status = Result.ABSENT;
        else if (value >= 40)
            status = Result.PASS;
        else
            status = Result.FAIL;
    }

    void display() {
        System.out.print("USN : " + usn  );
        System.out.print("Name : "  + name);
        System.out.print("Marks : " + marks);
        System.out.print("Status : "+ status);
    }
}

class lab8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Name :");
        String name = sc.next();
        System.out.println("USN : ");
        String usn = sc.next();
        System.out.println("Marks :");
        int m = sc.nextInt();
        Student s1 = new Student(usn, name, m);
        s1.display();
    }
}