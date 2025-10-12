package iuh.fit.se.di_xml_demo.School;

public class Student {
    private String id;
    private String name;
    private Class _class;

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public Student() {}

    public Student(String id, String name, Class _class) {
        this.id = id;
        this.name = name;
        this._class = _class;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Class get_class() {
        return _class;
    }
    public void set_class(Class _class) {
        this._class = _class;
    }

    @Override
    public String toString() {
        return "Mã SV: " + id + "\n" +
                "Thông tin: " + name + "\n" +
                "Lớp: " + (_class != null ? _class.getClassId() + " - " + _class.getClassName() : "Chưa có lớp") + "\n";
    }
}
