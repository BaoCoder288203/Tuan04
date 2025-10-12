package iuh.fit.se.di_xml_demo.Person;

import java.util.List;

public class Person {
    private String name;
    private List<String> mail;
    private List<Address> address;
    private String age;

    public Person() {
    }

    public Person(String name, List<String> mail, List<Address> address, String age) {
        this.name = name;
        this.mail = mail;
        this.address = address;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<String> getMail() {
        return mail;
    }

    public void setMail(List<String> mail) {
        this.mail = mail;
    }

    public List<Address> getAddress() {
        return address;
    }

    public void setAddress(List<Address> address) {
        this.address = address;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return  "name='" + name + '\'' +
                ", age='" + age + '\'' +
                ", addresses=" + address.toString() +
                ", emails=" + mail;
    }
}
