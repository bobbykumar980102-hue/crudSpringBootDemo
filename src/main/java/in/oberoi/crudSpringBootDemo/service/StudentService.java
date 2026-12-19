package in.oberoi.crudSpringBootDemo.service;

import in.oberoi.crudSpringBootDemo.dto.*;
import in.oberoi.crudSpringBootDemo.entity.Student;
import in.oberoi.crudSpringBootDemo.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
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




    public GetResponseDto getStudent(Long id){
        Optional<Student> studentRes = studentRepository.findByIdAndDeletedIsFalse(id);
        if(studentRes.isPresent()){
            Student student =  studentRes.get();
            return mapGetResponseToDto(student);
        }
        return null;
        //select  * from student where id = id And delete = false
    }




    public List<GetResponseDto> getAllStudent(){
        List<Student> studentList = studentRepository.findByDeletedIsFalse();
        List<GetResponseDto> studentResponseDTOS = new ArrayList<>();
        for(int i=0;i<studentList.size();i++){
            Student stu = studentList.get(i);
            GetResponseDto respStu = mapGetResponseToDto(stu);
            studentResponseDTOS.add(respStu);

        }
        return studentResponseDTOS;
    }

    //select * from student where deleted= false;




    public UpdateStudentResponseDto upadateStudent(Long id, UpdateStudentRequestDto studentReq){
        Optional<Student> existingStudent = studentRepository.findByIdAndDeletedIsFalse(id);
        if(existingStudent.isEmpty()){
            return null;
        }

        Student studentToSave = existingStudent.get();

        studentToSave.setName(studentReq.getName());
        studentToSave.setRollNo(studentReq.getRollNo());
        studentToSave.setSubject(studentReq.getSubject());
        studentToSave.setAge(studentReq.getAge());
        studentToSave.setUpdatedAt(LocalDateTime.now());

        studentToSave.setDeleted(false);
        Student savedStudent =  studentRepository.save(studentToSave);
        return mapToUpdateDto(savedStudent);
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

    private UpdateStudentResponseDto mapToUpdateDto(Student student){

        UpdateStudentResponseDto studentResponseDTO = new UpdateStudentResponseDto();

        studentResponseDTO.setId(student.getId());
        studentResponseDTO.setName(student.getName());
        studentResponseDTO.setAge(student.getAge());
        studentResponseDTO.setEmail(student.getEmail());
        studentResponseDTO.setRollNo(student.getRollNo());
        studentResponseDTO.setSubject(student.getSubject());
        studentResponseDTO.setUpdatedAt(student.getUpdatedAt());
        studentResponseDTO.setMessage("Student Updated Successfully!");
        return studentResponseDTO;
    }

    private GetResponseDto mapGetResponseToDto(Student student){

        GetResponseDto getResponseDto = new GetResponseDto();

        getResponseDto.setId(student.getId());
        getResponseDto.setName(student.getName());
        getResponseDto.setAge(student.getAge());
        getResponseDto.setEmail(student.getEmail());
        getResponseDto.setRollNo(student.getRollNo());
        getResponseDto.setSubject(student.getSubject());
        getResponseDto.setCreatedAt(student.getCreatedAt());
        getResponseDto.setUpdatedAt(student.getUpdatedAt());

        return getResponseDto;

    }

}
