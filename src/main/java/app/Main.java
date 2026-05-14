package app;

import app.DAO.StudentDAO;
import app.entities.Homework;
import app.entities.Student;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        try (EntityManagerFactory emf =
                     Persistence.createEntityManagerFactory("hillel-persistence-unit")) {

            StudentDAO dao = new StudentDAO(emf);

            Scanner scanner = new Scanner(System.in);

            while (true) {

                System.out.println("\nMENU:");
                System.out.println("1 - Create student");
                System.out.println("2 - Update student");
                System.out.println("3 - Find all students");
                System.out.println("4 - Find by id");
                System.out.println("5 - Find by email");
                System.out.println("6 - Delete student");
                System.out.println("7 - Add homework to student");
                System.out.println("8 - Get all homeworks by student");
                System.out.println("0 - Exit");

                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {

                    case 1 -> {
                        Student student = new Student();

                        System.out.print("First name: ");
                        student.setFirstName(scanner.nextLine());

                        System.out.print("Last name: ");
                        student.setLastName(scanner.nextLine());

                        System.out.print("Email: ");
                        student.setEmail(scanner.nextLine());

                        dao.save(student);

                        System.out.println("Student saved!");
                    }

                    case 2 -> {

                        System.out.print("Enter student id: ");
                        Long id = scanner.nextLong();
                        scanner.nextLine();

                        Student student = dao.findById(id);

                        if (student == null) {
                            System.out.println("Student not found");
                            break;
                        }

                        System.out.print("New first name: ");
                        student.setFirstName(scanner.nextLine());

                        System.out.print("New last name: ");
                        student.setLastName(scanner.nextLine());

                        System.out.print("New email: ");
                        student.setEmail(scanner.nextLine());

                        dao.update(student);

                        System.out.println("Student updated!");
                    }

                    case 3 -> {
                        dao.findAll().forEach(System.out::println);
                    }

                    case 4 -> {
                        System.out.print("Enter id: ");
                        Long id = scanner.nextLong();

                        Student student = dao.findById(id);
                        if (student == null) {
                            System.out.println("Student not found");
                        } else {
                            System.out.println(student);
                        }
                    }

                    case 5 -> {
                        System.out.print("Enter student email: ");
                        String email = scanner.nextLine();

                            Student student = dao.findByEmail(email);
                            if(student == null) {
                                System.out.println("Student not found");
                            } else {
                                System.out.println(student);
                            }
                    }


                    case 6 -> {
                        System.out.print("Enter id: ");
                        Long id = scanner.nextLong();

                        boolean deleted = dao.deleteById(id);

                        System.out.println("Deleted: " + deleted);
                    }

                    case 7 -> {

                        System.out.print("Student id: ");
                        Long studentId = scanner.nextLong();
                        scanner.nextLine();

                        Student student = dao.findByIdWithHomeworks(studentId);

                        if (student == null) {
                            System.out.println("Student not found");
                            break;
                        }

                        Homework homework = new Homework();

                        System.out.print("Description: ");
                        homework.setDescription(scanner.nextLine());

                        homework.setDeadline(LocalDate.now().plusDays(7));

                        System.out.print("Mark: ");
                        homework.setMark(scanner.nextInt());
                        scanner.nextLine();

                        student.addHomework(homework);

                        dao.update(student);

                        System.out.println("Homework added!");
                    }

                    case 8 -> {

                        System.out.print("Student id: ");
                        Long id = scanner.nextLong();

                        Student student = dao.findByIdWithHomeworks(id);

                        if (student != null) {
                            if (student.getHomeworks().isEmpty()) {
                                System.out.println("No homeworks found!");
                            } else {
                                student.getHomeworks().forEach(System.out::println);
                            }
                        } else  {
                            System.out.println("Student not found!");
                        }
                    }

                    case 0 -> {
                        System.out.println("Bye!");
                        return;
                    }

                    default -> System.out.println("Wrong choice");
                }
            }
        }
    }
}
