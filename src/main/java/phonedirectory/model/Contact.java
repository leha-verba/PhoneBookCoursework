package phonedirectory.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Contact implements Serializable, Comparable<Contact> {
    private static final long serialVersionUID = 1L;

    private String id;
    private String lastName;
    private String firstName;
    private String middleName;
    private List<PhoneNumber> phoneNumbers;

    public Contact() {
        this.id = UUID.randomUUID().toString();
        this.phoneNumbers = new ArrayList<>();
    }

    public Contact(String lastName, String firstName, String middleName) {
        this();
        this.lastName = lastName;
        this.firstName = firstName;
        this.middleName = middleName;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public List<PhoneNumber> getPhoneNumbers() {
        return phoneNumbers;
    }

    public void setPhoneNumbers(List<PhoneNumber> phoneNumbers) {
        this.phoneNumbers = phoneNumbers;
    }

    public void addPhoneNumber(PhoneNumber phoneNumber) {
        this.phoneNumbers.add(phoneNumber);
    }

    public void removePhoneNumber(PhoneNumber phoneNumber) {
        this.phoneNumbers.remove(phoneNumber);
    }

    public String getFullName() {
        return lastName + " " + firstName + (middleName != null ? " " + middleName : "");
    }

    public String getPhoneNumbersAsString() {
        StringBuilder sb = new StringBuilder();
        for (PhoneNumber pn : phoneNumbers) {
            sb.append(pn.toString()).append("; ");
        }
        return sb.toString();
    }

    @Override
    public int compareTo(Contact other) {
        int result = this.lastName.compareToIgnoreCase(other.lastName);
        if (result != 0) return result;

        result = this.firstName.compareToIgnoreCase(other.firstName);
        if (result != 0) return result;

        if (this.middleName != null && other.middleName != null) {
            return this.middleName.compareToIgnoreCase(other.middleName);
        }
        return 0;
    }

    @Override
    public String toString() {
        return getFullName() + " [" + getPhoneNumbersAsString() + "]";
    }
}