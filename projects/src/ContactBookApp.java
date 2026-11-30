public class ContactBookApp {
    public static void main(String[] args) {
        ContactBook contactBook = new ContactBook();

        contactBook.addContact(new Contact("+380501112233", "Олена", "olena@example.com"));
        contactBook.addContact(new Contact("+380672223344", "Андрій", "andriy@example.com"));
        contactBook.addContact(new Contact("+380933334455", "Катерина", "kateryna@example.com"));

        System.out.println();
        contactBook.displayAllContacts();

        System.out.println();
        String searchPhone = "+380672223344";
        Contact found = contactBook.findContact(searchPhone);
        if (found != null) {
            System.out.println("Знайдено за номером " + searchPhone + ": " + found);
        } else {
            System.out.println("Контакт не знайдено.");
        }

        System.out.println();
        contactBook.removeContact("+380501112233");

        System.out.println();
        contactBook.displayAllContacts();
    }
}
