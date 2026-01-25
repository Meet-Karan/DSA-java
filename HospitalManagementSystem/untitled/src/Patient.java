public class Patient<T> {
    private String name;
    private String symptoms;
    private int severity;
    private Patient<T> next;

    public Patient(String name, String symptoms,  int severity) {
        this.name = name;
        this.symptoms = symptoms;
        this.severity = severity;
        this.next = null;
    }

    public String getName() {
        return name;
    }

    public String getSymptoms() {
        return symptoms;
    }

    public int getSeverity() {
        return severity;
    }

    public Patient<T> getNext() {
        return next;
    }

    public void setNext(Patient next) {
        this.next = next;
    }

    public String toString() {
        return "Name: " + name +
                " | Severity: " + severity +
                " | Symptoms: " + symptoms;
    }

}
