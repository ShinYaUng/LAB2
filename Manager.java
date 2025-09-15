public class Manager extends Person {
    private String loginId;
    private String password;

    public Manager(String citizenId, String fullName, String gender, String loginId, String password) {
        super(citizenId, fullName, gender);
        this.loginId = loginId;
        this.password = password;
    }

    public String getLoginId() {
        return loginId;
    }

    public boolean login(String inputPassword) {
        return this.password.equals(inputPassword);
    }
}
