package phonedirectory.model;

import java.io.Serializable;

public class PhoneNumber implements Serializable {
    private static final long serialVersionUID = 1L;

    private String number;
    private PhoneType type;

    public PhoneNumber() {
        this("", PhoneType.MOBILE);
    }

    public PhoneNumber(String number, PhoneType type) {
        this.number = number;
        this.type = type;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public PhoneType getType() {
        return type;
    }

    public void setType(PhoneType type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return type.toString() + ": " + number;
    }
}