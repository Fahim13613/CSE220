// NO NEED THIS SUBMIT THIS CLASS
public class WRM {
    Patient dh;

    // The constructor is already created for you
    public WRM() {
        dh = new Patient(null, null, null, null, null, null);
        dh.next = dh;
        dh.prev = dh;
    }

    public void registerPatient(int id, String name, int age, String bloodgroup) {
        Patient p = new Patient(id, name, age, bloodgroup, null, null);
        Patient tail = dh.prev;
        tail.next = p;
        p.prev = tail;
        p.next = dh;
        dh.prev = p;
        System.out.println("Patient " + name + " registered successfully.");

    }

    public void servePatient() {
        Patient first = dh.next;
        dh.next = first.next;
        first.next.prev = dh;
        System.out.println("Serving patient " + first.name);
    }

    public void showAllPatient() {
        Patient temp = dh.next;
        while (temp != dh) {
            System.out.println(temp.id + " ");
            temp = temp.next;
        }
    }

    public Boolean canDoctorGoHome() {

        return dh.next == dh;
    }

    public void cancelAll() {
        dh.next = dh;
        dh.prev = dh;
        System.out.println("All appointments have been cancelled");
    }

    public void reverseTheLine() {
        Patient temp = dh.prev;
        Patient curr = dh.prev;
        Patient prev = dh;
        while (curr != dh) {
            prev = curr.next;
            curr.next = curr.prev;
            curr.prev = prev;
            curr = curr.next;

        }
        dh.prev = dh.next;
        dh.next = temp;
        System.out.println("The lsit has been reversed");
    }

}
