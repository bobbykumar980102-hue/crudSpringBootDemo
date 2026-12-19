package in.oberoi.crudSpringBootDemo.service;

import in.oberoi.crudSpringBootDemo.dto.CreateStudentRequestDTO;
import in.oberoi.crudSpringBootDemo.dto.CreateStudentResponseDTO;
import in.oberoi.crudSpringBootDemo.entity.Student;
import in.oberoi.crudSpringBootDemo.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    public CreateStudentResponseDTO createStudent(CreateStudentRequestDTO studentRequestDTO){
        Student student = mapToEntity(studentRequestDTO);

        student.setCreatedAt(LocalDateTime.now());
        student.setUpdatedAt(LocalDateTime.now());

        Student studentResp = studentRepository.save(student);
        return mapToDto(studentResp);

    }




    public Student getStudent(Long id){
        Optional<Student> studentRes = studentRepository.findByIdAndDeletedIsFalse(id);
        if(studentRes.isPresent()){
            return studentRes.get();
        }
        return null;
        //select  * from student where id = id And delete = false
    }




    public List<Student> getAllStudent(){
        List<Student> studentList = studentRepository.findByDeletedIsFalse();
        return studentList;
    }

    //select * from student where deleted= false;




    public Student upadateStudent(Long id, Student studentReq){
        Optional<Student> existingStudent = studentRepository.findByIdAndDeletedIsFalse(id);
        if(existingStudent.isEmpty()){
            return null;
        }

        Student studentToSave = existingStudent.get();

        studentToSave.setName(studentReq.getName());
        studentToSave.setRollNo(studentReq.getRollNo());
        studentToSave.setSubject(studentReq.getSubject());
        studentToSave.setEmail(studentReq.getEmail());
        studentToSave.setAge(studentReq.getAge());

        studentToSave.setDeleted(false);
        return studentRepository.save(studentToSave);
    }




    public Boolean deleteStudent(Long id){

        Boolean isExistingStudent = studentRepository.existsById(id);
        if(!isExistingStudent){
            return false;
        }
        studentRepository.deleteById(id);
        return true;
    }




    public Boolean deleteStudentSoftly(Long id){
        Optional<Student> isExistingStudent = studentRepository.findByIdAndDeletedIsFalse(id);
        if(isExistingStudent.isPresent()){
            Student stu = isExistingStudent.get();
            stu.setDeleted(true);
            studentRepository.save(stu);
            return true;
        }
        return false;
    }

    private Student mapToEntity(CreateStudentRequestDTO studentRequestDTO){
        Student student = new Student();

        student.setName(studentRequestDTO.getName());
        student.setAge(studentRequestDTO.getAge());
        student.setEmail(studentRequestDTO.getEmail());
        student.setRollNo(studentRequestDTO.getRollNo());
        student.setSubject(studentRequestDTO.getSubject());

        student.setDeleted(false);

        return student;
    }
    private CreateStudentResponseDTO mapToDto(Student student){

        CreateStudentResponseDTO studentResponseDTO = new CreateStudentResponseDTO();

        studentResponseDTO.setId(student.getId());
        studentResponseDTO.setName(student.getName());
        studentResponseDTO.setAge(student.getAge());
        studentResponseDTO.setEmail(student.getEmail());
        studentResponseDTO.setRollNo(student.getRollNo());
        studentResponseDTO.setSubject(student.getSubject());
        studentResponseDTO.setCreatedAt(student.getCreatedAt());
        studentResponseDTO.setUpdatedAt(student.getUpdatedAt());
        studentResponseDTO.setMessage("Student created Successfully!");
        return studentResponseDTO;
    }


}
