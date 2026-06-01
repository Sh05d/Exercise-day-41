package org.example.exerciseday39.Repository;

import org.example.exerciseday39.Model.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher,Integer> {
    Teacher findTeacherById(Integer id);

    @Query("select t from Teacher t join t.courses c where c.id=?1")
    Teacher findTeacherByCourseId(Integer courseId);
}
