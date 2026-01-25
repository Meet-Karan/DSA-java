public class PriorityQueue<T> {
    private Patient<T> front;
    private Patient<T> rear;

    public PriorityQueue() {
        this.front = null;
        this.rear = null;
    }

    public void enqueue(String name,  String symptom, int severity) {
        Patient newPatient = new Patient(name, symptom, severity);

        if (front == null){
            front = rear = newPatient;
            return;
        }

        if (severity > front.getSeverity()){
            newPatient.setNext(front);
            front = newPatient;
            return;
        }

        Patient<T> temp = front;
        while (temp.getNext() != null  && temp.getNext().getSeverity() >= severity){
            temp = temp.getNext();
        }

        newPatient.setNext(temp.getNext());
        temp.setNext(newPatient);

        if (newPatient.getNext() == null){
            rear = newPatient;
        }
    }

    public Patient dequeue() {
        if (front == null) {
            System.out.println("No patient in the queue");
            return null;
        }

        Patient treated = front;
        front = front.getNext();

        if (front == null) {
            rear = null;
        }

        treated.setNext(null);
        return treated;
    }




    public void displayPatients() {
        if (front == null) {
            System.out.println("No patients in the queue.\n");
            return;
        }

        System.out.println("CURRENT PATIENT LIST (HIGH → LOW PRIORITY)");

        Patient temp = front;
        int no = 1;

        while (temp != null) {
            System.out.println(no + ". " + temp);
            temp = temp.getNext();
            no++;
        }
    }

}
