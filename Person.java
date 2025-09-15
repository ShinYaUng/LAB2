public class Person {
    private String citizenId;
    private String fullName;
    private String gender;

    public Person(String citizenId, String fullName, String gender) {
        this.citizenId = citizenId;
        this.fullName = fullName;
        this.gender = gender;
    }

    public String getCitizenId() {
        return citizenId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getGender() {
        return gender;
    }
}
