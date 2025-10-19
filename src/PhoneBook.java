public class PhoneBook {

    Contact[] contactsArray = new Contact[10];
    int numberOfContacts = 0;

    void add(String surname, String name, String phoneNumber) {

        if (numberOfContacts == contactsArray.length) {
            Contact[] newContactsArray = new Contact[contactsArray.length * 2];
            for (int i = 0; i < newContactsArray.length; i++) {
                newContactsArray[i] = contactsArray[i];
            }
            contactsArray = newContactsArray;
        }
        contactsArray[numberOfContacts] = new Contact(numberOfContacts, surname, name, phoneNumber);
        numberOfContacts++;
    }

    void get(String surname) {
        for (int i = 0; i < numberOfContacts; i++) {
            if (contactsArray[i].surname.equals(surname)) {
                contactsArray[i].PrintContact();
            }
        }
    }
}
