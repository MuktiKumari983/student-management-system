import java.util.ArrayList;
import java.util.List;

public class StudentService {
    private final List<Student> students=new ArrayList<>();
    public boolean addStudent(Student student){
        if(student==null||getStudentById(student.getId())!=null){
            return  false;
        }
        students.add(student);
        return true;
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }
    public Student getStudentById(int id){
        for (Student student: students){
            if(student.getId()==id){
                return student;
            }
        }
        return null;
    }
    public boolean updateStudent(int id,String name,String email){
        Student existing=getStudentById(id);
        if(existing==null){
            return false;
        }
        existing.setName(name);
        existing.setEmail(email);
        return true;
    }
    public boolean deleteStudent(int id){
        return students.removeIf(student -> student.getId()==id);
    }
}
