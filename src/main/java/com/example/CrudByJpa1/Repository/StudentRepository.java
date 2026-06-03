package com.example.CrudByJpa1.Repository;

import com.example.CrudByJpa1.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student,Integer> {
       List<Student> findByGenderAndTech(String gender,String tech);

       List<Student> findByNameAndTech(String name, String tech);

       List<Student> findByTech(String tech);

       @Query(nativeQuery = true,
              value="SELECT * FROM student WHERE gender=:gender AND tech=:tech")
       List<Student> findByGenAndTech(@Param("gender")String gender,
                                      @Param("tech") String tech);

       @Query("SELECT s FROM Student s WHERE s.name='jeni' ")
       List<Student> findByName();

}