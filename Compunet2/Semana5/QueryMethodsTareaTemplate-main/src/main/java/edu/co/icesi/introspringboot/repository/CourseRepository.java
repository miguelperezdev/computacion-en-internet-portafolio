package edu.co.icesi.introspringboot.repository;

import edu.co.icesi.introspringboot.entity.Course;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface CourseRepository extends CrudRepository<Course, Long> {
    List<Course> findByName(String name);

    // con el _ se accedee a las propiedades del profesor, este es un paso para la consulta de la DB
    List<Course> findByProfessor_NameOrderByName(String name);
}
