package cz.cvut.fel.nss.sem.dto;

public class UserRegistrationRequestDto {
    private String firstName;
    private String lastName;
    private String username;
    private String password;
    private String mailAddress;
    private String phoneNumber;
    private String phoneCode;
    private String city;
    private String street;
    private String houseNumber;
    private String postalCode;

    public String getPostalCode() {
        return postalCode;
    }

    public String getHouseNumber() {
        return houseNumber;
    }

    public String getStreet() {
        return street;
    }

    public String getCity() {
        return city;
    }

    public String getPhoneCode() {
        return phoneCode;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getMailAddress() {
        return mailAddress;
    }

    public String getPassword() {
        return password;
    }

    public String getUsername() {
        return username;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFirstName() {
        return firstName;
    }
}
