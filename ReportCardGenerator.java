import java.io.*;
import java.util.Scanner;

public class ReportCardGenerator {

    static String calculateGrade(double percentage) {
        if (percentage >= 90)
            return "A+";
        else if (percentage >= 80)
            return "A";
        else if (percentage >= 70)
            return "B";
        else if (percentage >= 60)
            return "C";
        else if (percentage >= 40)
            return "D";
        else
            return "F";
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== REPORT CARD GENERATOR =====");
        System.out.println("1. Enter student details");
        System.out.println("2. Generate report from existing file");
        System.out.print("Enter choice: ");

        String choice = sc.nextLine();

        try {

            if (choice.equals("1")) {

                System.out.print("Enter number of students: ");
                int n = Integer.parseInt(sc.nextLine());

                if (n <= 0) {
                    System.out.println("Invalid student count.");
                    return;
                }

                try (FileWriter input = new FileWriter("marks.txt")) {

                    for (int i = 0; i < n; i++) {

                        System.out.println("\nStudent " + (i + 1));

                        System.out.print("Enter name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter subject 1 marks: ");
                        int m1 = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter subject 2 marks: ");
                        int m2 = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter subject 3 marks: ");
                        int m3 = Integer.parseInt(sc.nextLine());

                        if (m1 < 0 || m1 > 100 ||
                            m2 < 0 || m2 > 100 ||
                            m3 < 0 || m3 > 100 ||
                            name.trim().isEmpty() || name.contains(",")) {

                            System.out.println("Invalid student details.");
                            i--;
                            continue;
                        }

                        input.write(name + "," + m1 + "," +
                                    m2 + "," + m3 + "\n");
                    }
                }

            } else if (!choice.equals("2")) {
                System.out.println("Invalid choice.");
                return;
            }

            try (BufferedReader reader =
                     new BufferedReader(new FileReader("marks.txt"));

                 FileWriter writer = new FileWriter("report.txt")) {

                String line;

                System.out.println("\n===== STUDENT REPORT =====");
                writer.write("===== STUDENT REPORT =====\n\n");

                while ((line = reader.readLine()) != null) {

                    String[] data = line.split(",");

                    if (data.length != 4) {
                        System.out.println("Invalid student record.");
                        continue;
                    }

                    try {

                        String name = data[0];

                        int m1 = Integer.parseInt(data[1].trim());
                        int m2 = Integer.parseInt(data[2].trim());
                        int m3 = Integer.parseInt(data[3].trim());

                        if (m1 < 0 || m1 > 100 ||
                            m2 < 0 || m2 > 100 ||
                            m3 < 0 || m3 > 100) {

                            System.out.println("Invalid marks for " + name);
                            continue;
                        }

                        int total = m1 + m2 + m3;

                        double percentage = total / 3.0;

                        String grade = calculateGrade(percentage);

                        String report = String.format(
                            "Student: %s%n" +
                            "Total Marks: %d/300%n" +
                            "Percentage: %.2f%%%n" +
                            "Grade: %s%n%n",
                            name, total, percentage, grade
                        );

                        System.out.print(report);
                        writer.write(report);

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid marks format.");
                    }
                }
            }

            System.out.println("Report saved successfully!");

        } catch (FileNotFoundException e) {
            System.out.println("Required file not found.");

        } catch (NumberFormatException e) {
            System.out.println("Please enter valid numbers.");

        } catch (IOException e) {
            System.out.println("Error processing file.");

        } finally {
            sc.close();
        }
    }
}
