import java.util.ArrayList;
import java.util.List;

public class LoginService {
    private final List<Student> students=new ArrayList<>();
    public LoginService(){
        students.add(new Student("student@gmail.com", "java123"));
        students.add(new Student("riya@college.edu", "pass456"));
        students.add(new Student("aman@college.edu", "secure789"));
    }
    public void registerStudentStudent(Student student){
        if(student!=null){
            students.add(student);
        }
    }
    public boolean authenticate(String email,String password){
        if(email==null||password==null){
            return false;
        }
        for(Student student:students){
            if(student.getEmail().equals(email)&&student.getPassword().equals(password)){
                return  true;
            }
        }
        return false;
    }
}
