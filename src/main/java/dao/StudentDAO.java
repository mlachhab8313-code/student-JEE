package dao;

import model.Student;
import java.util.List;

// Interface = liste des opérations possibles sur les étudiants
public interface StudentDAO {
    void           add(Student s);
    List<Student>  getAll();
    Student        getById(long id);
    void           update(Student s);
    void           delete(long id);
}
