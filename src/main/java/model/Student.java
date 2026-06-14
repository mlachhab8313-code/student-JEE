package model;

// La classe Student représente un étudiant
// Chaque champ = une colonne dans la table MySQL
public class Student {

    private long   id;
    private String name;
    private String email;
    private String course;

    // Constructeur vide (obligatoire)
    public Student() {}

    // Constructeur avec tous les champs
    public Student(long id, String name, String email, String course) {
        this.id     = id;
        this.name   = name;
        this.email  = email;
        this.course = course;
    }

    // Getters et Setters
    public long   getId()     { return id; }
    public String getName()   { return name; }
    public String getEmail()  { return email; }
    public String getCourse() { return course; }

    public void setId(long id)         { this.id = id; }
    public void setName(String name)   { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setCourse(String c)    { this.course = c; }
}
