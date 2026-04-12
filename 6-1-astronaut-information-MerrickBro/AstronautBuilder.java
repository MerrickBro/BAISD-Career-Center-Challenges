public class AstronautBuilder {
    // Create your fields for name, age, address, and phone number.
    String name;
    int age;
    String address;
    String phone;

    // The setName method sets the person's name.
    public void setName(String input) {
        this.name = input;
    }

    // The setAge method sets the person's age.
    public void setAge(int input) {
        this.age = input;
    }
    
    // The setAddress method sets the person's address.
    public void setAddress(String input) {
        this.address = input;
    }
    
    // The setPhone method sets the person's phone number.
    public void setPhone(String input) {
        this.phone = input;
    }
    
    // The getName method returns the person's name.
    public String getName() {
        return this.name;
    }
    
    // The getAge method returns the person's age.
    public int getAge() {
        return this.age;
    }
    
    // The getAddress method returns the person's address.
    public String getAddress() {
        return this.address;
    }
    
    // The getPhone method returns the person's phone number.
    public String getPhone() {
        return this.phone;
    }
}
// Help from ChatGPT. `https://chatgpt.com/share/68e3c9b3-4b10-800c-b1ac-715750691617`