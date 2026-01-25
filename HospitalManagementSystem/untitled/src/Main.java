import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        Scanner sc = new Scanner(System.in);
            int option;

        do {
            System.out.println("\nSelect an option:");
            System.out.println("1. Add New Patient");
            System.out.println("2. Treat Next Patient");
            System.out.println("3. Display Patient List");
            System.out.println("4. Exit System");
            System.out.print("Your choice: ");

            option = sc.nextInt();
            sc.nextLine();

            switch (option) {

                case 1:
                    System.out.print("Enter Patient Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Symptoms: ");
                    String symptom = sc.nextLine();

                    int severity;
                    do {
                        System.out.print("Enter Severity (1-5): ");
                        severity = sc.nextInt();
                        sc.nextLine();
                    } while (severity < 1 || severity > 5);

                    pq.enqueue(name, symptom, severity);
                    System.out.println("\n✔ Patient added successfully!");
                    break;

                case 2:
                    Patient treated = pq.dequeue();
                    if (treated != null) {
                        System.out.println("\nTreating Patient:");
                        System.out.println(treated);
                    } else {
                        System.out.println("\nNo patients to treat!");
                    }
                    break;

                case 3:
                    pq.displayPatients();
                    break;

                case 4:
                    System.out.println("\nSystem closed.");
                    break;

                default:
                    System.out.println("\nInvalid Option. Try again.");
            }


        }while (option!=4);
        sc.close();
    }
}