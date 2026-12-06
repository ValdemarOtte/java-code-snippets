public class Student {
    private String firstName;
    private String lastName = "lastName-default";

    public String getFirstName() {
        return firstName;
    }
    public void printFullName() {
        System.out.println(firstName + " " + lastName);
    }
    public void setName(String name) {
        this.firstName = name;
    }
    public void setFullName(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public static void main(String[] args) {
        Student s1 = new Student();
        s1.setName("Valdemar");
        String firstName = s1.getFirstName();
        System.out.println(firstName);
        s1.printFullName();
        s1.setFullName("Peter", "Ole");
        s1.printFullName();

    }
}


