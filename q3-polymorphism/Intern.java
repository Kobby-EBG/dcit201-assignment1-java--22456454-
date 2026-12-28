// NAME: Emmanuel Baffour Gyawu
// STUDENT ID: 22456454
// QUESTION:3
public class Intern extends Employee {
    public Intern(String name, String staffId) {
        super(name, staffId, 1200.0);
    }

    @Override
    public String getRole() { return "Intern"; }
}
