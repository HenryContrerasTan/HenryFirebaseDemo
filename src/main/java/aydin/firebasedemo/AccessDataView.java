package aydin.firebasedemo;

import javafx.beans.property.*;

public class AccessDataView {

    private final StringProperty personName = new SimpleStringProperty();
    private final IntegerProperty age = new SimpleIntegerProperty();
    private final StringProperty phoneNumber = new SimpleStringProperty();

    private final ReadOnlyBooleanWrapper writePossible = new ReadOnlyBooleanWrapper();

    public AccessDataView() {

        writePossible.bind(personName.isNotEmpty().and(phoneNumber.isNotEmpty()));
    }

    public StringProperty personNameProperty() {
        return personName;
    }

    public String getPersonName() {
        return personName.get();
    }

    public void setPersonName(String name) {
        this.personName.set(name);
    }

    public IntegerProperty ageProperty() {
        return age;
    }

    public int getAge() {
        return age.get();
    }

    public void setAge(int value) {
        this.age.set(value);
    }

    public StringProperty phoneNumberProperty() {
        return phoneNumber;
    }

    public String getPhoneNumber() {
        return phoneNumber.get();
    }

    public void setPhoneNumber(String number) {
        this.phoneNumber.set(number);
    }

    public ReadOnlyBooleanProperty isWritePossibleProperty() {
        return writePossible.getReadOnlyProperty();
    }

    public boolean isWritePossible() {
        return writePossible.get();
    }
}

