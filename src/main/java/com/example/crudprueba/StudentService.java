package com.example.crudprueba;

import java.util.List;
import java.util.Optional;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
 
@Service
public class StudentService {
 
	@Autowired
	StudentRepository studentRepository;
	
	public List<Student> getStudents(){
		return studentRepository.findAll();
	}
	public Optional<Student> getStudent(Long id){
		 return studentRepository.findById(id);
	}
 
	public void saverOrUpdate(Student student) {
		studentRepository.save(student);
	}
	
	public void delete(Long id) {
		studentRepository.deleteById(id);{
			}
		}
}
