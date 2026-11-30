import java.util.HashMap;

public class ContactBook {
    private HashMap<String, Contact> contacts = new HashMap<>();

    public void addContact(Contact contact) {
        contacts.put(contact.getPhoneNumber(), contact);
        System.out.println("Додано: " + contact.getName() + " (" + contact.getPhoneNumber() + ")");
    }

    public boolean removeContact(String phoneNumber) {
        Contact removed = contacts.remove(phoneNumber);
        if (removed != null) {
            System.out.println("Видалено контакт: " + removed.getName());
            return true;
        } else {
            System.out.println("Контакт з номером " + phoneNumber + " не знайдено.");
            return false;
        }
    }

    public Contact findContact(String phoneNumber) {
        return contacts.get(phoneNumber);
    }

    public void displayAllContacts() {
        if (contacts.isEmpty()) {
            System.out.println("Книга контактів порожня.");
            return;
        }
        System.out.println("=== Усі контакти (" + contacts.size() + ") ===");
        for (Contact contact : contacts.values()) {
            System.out.println(contact);
        }
    }
}