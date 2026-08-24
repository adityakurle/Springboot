package com.student.registration.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.student.registration.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

}
