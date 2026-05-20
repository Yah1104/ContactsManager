public class Main {
        public static void main(String [] args){
            ContactsManager myContactsManager = new
                    ContactsManager();
                    // Ajout de 5 contacts

                Contact contact1 = new Contact();
                contact1.name = "Marie";
                contact1.phoneNumber = "0769017774";
                myContactsManager.addContact(contact1);

                Contact contact2 = new Contact();
                contact2.name = "Jean";
                contact2.phoneNumber = "0779302137";
                myContactsManager.addContact(contact2);

                Contact contact3 = new Contact();
                contact3.name = "Adjoua";
                contact3.phoneNumber = "0714366080";
                myContactsManager.addContact(contact3);

                Contact contact4 = new Contact();
                contact4.name = "Brice";
                contact4.phoneNumber = "0576638467";
                myContactsManager.addContact(contact4);

                Contact contact5 = new Contact();
                contact5.name = "Jean";
                contact5.phoneNumber = "0544438294";
                myContactsManager.addContact(contact5);


                    // Recherche d’un contact
                Contact result = myContactsManager.searchContact("Adjoua");
                if (result != null) {
                        System.out.println("Numéro : " + result.phoneNumber);
                } else {
                        System.out.println("Contact non trouvé !");
                }
        }



}
