public class Contact {
    int number;
    String surname;
    String name;
    String phoneNumber;

    public Contact(int number, String surname, String name, String phoneNumber) {
        this.number = number;
        this.surname = surname;
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    public void PrintContact() {
        System.out.println(number + ". " + surname + " " + name + " " + phoneNumber);
    }
}
