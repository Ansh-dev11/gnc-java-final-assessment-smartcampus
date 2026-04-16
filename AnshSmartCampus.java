import java.util.*;

// Custom Exception
class AnshDataException extends Exception {
    public AnshDataException(String msg) {
        super(msg);
    }
}

// Student
class AnshStudent {
    int id;
    String name, email;

    AnshStudent(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public String toString() {
        return id + " | " + name + " | " + email;
    }
}

// Course
class AnshCourse {
    int id;
    String title;
    double fee;

    AnshCourse(int id, String title, double fee) throws AnshDataException {
        if (fee < 0) throw new AnshDataException("Invalid fee");
        this.id = id;
        this.title = title;
        this.fee = fee;
    }

    public String toString() {
        return id + " | " + title + " | Fee: " + fee;
    }
}

// Enrollment
class AnshEnrollment {
    Map<AnshStudent, List<AnshCourse>> data = new HashMap<>();

    void add(AnshStudent s, AnshCourse c) {
        data.putIfAbsent(s, new ArrayList<>());
        data.get(s).add(c);
    }

    void display() {
        for (AnshStudent s : data.keySet()) {
            System.out.println("\n" + s);
            for (AnshCourse c : data.get(s)) {
                System.out.println(" -> " + c);
            }
        }
    }
}

// Thread
class AnshWorker extends Thread {
    public void run() {
        try {
            System.out.println("Processing...");
            Thread.sleep(1200);
            System.out.println("Completed!");
        } catch (Exception e) {
            System.out.println("Thread error");
        }
    }
}

// MAIN
public class AnshSmartCampus {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        List<AnshStudent> students = new ArrayList<>();
        List<AnshCourse> courses = new ArrayList<>();
        AnshEnrollment system = new AnshEnrollment();

        while (true) {
            System.out.println("\n==== Ansh Smart System ====");
            System.out.println("1 Add Student");
            System.out.println("2 Add Course");
            System.out.println("3 Enroll");
            System.out.println("4 Show Students");
            System.out.println("5 Show Enrollments");
            System.out.println("6 Process");
            System.out.println("7 Exit");

            int ch = sc.nextInt();

            try {
                switch (ch) {

                    case 1:
                        System.out.print("ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Name: ");
                        String n = sc.nextLine();
                        System.out.print("Email: ");
                        String e = sc.nextLine();

                        students.add(new AnshStudent(id, n, e));
                        break;

                    case 2:
                        System.out.print("Course ID: ");
                        int cid = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Title: ");
                        String t = sc.nextLine();
                        System.out.print("Fee: ");
                        double f = sc.nextDouble();

                        courses.add(new AnshCourse(cid, t, f));
                        break;

                    case 3:
                        if (students.isEmpty() || courses.isEmpty()) {
                            System.out.println("Add data first");
                            break;
                        }

                        for (int i = 0; i < students.size(); i++)
                            System.out.println(i + " " + students.get(i));
                        int si = sc.nextInt();

                        for (int i = 0; i < courses.size(); i++)
                            System.out.println(i + " " + courses.get(i));
                        int ci = sc.nextInt();

                        system.add(students.get(si), courses.get(ci));
                        break;

                    case 4:
                        students.forEach(System.out::println);
                        break;

                    case 5:
                        system.display();
                        break;

                    case 6:
                        new AnshWorker().start();
                        break;

                    case 7:
                        System.exit(0);
                }

            } catch (Exception ex) {
                System.out.println("Invalid input");
                sc.nextLine();
            }
        }
    }
}
