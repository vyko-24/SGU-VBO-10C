package _c.vbo.sgu.server.modules.users;

public class UserDto {
    private String fullname;
    private String email;
    private String phoneNumber;

    public UserDto() {
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public User toEntity() {
        return new User(fullname, email, phoneNumber);
    }
}
