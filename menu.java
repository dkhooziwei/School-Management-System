package asystem;


public class menu {
    private String name, ic, email, contact, address, level, month;
    private String[] subjects;

    public menu(String name, String ic, String email, String contact,
                   String address, String level, String month, String[] subjects) {
        this.name = name;
        this.ic = ic;
        this.email = email;
        this.contact = contact;
        this.address = address;
        this.level = level;
        this.month = month;
        this.subjects = subjects;
    }

    public String toFileString() {
        return name + "," + ic + "," + email + "," + contact + "," +
               address + "," + level + "," + month + "," + String.join(";", subjects);
    }
}
