package org.example1.student.repo;

import org.example1.student.Entity.stu_Entity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//@Repository
public interface STURepo extends JpaRepository<stu_Entity,Integer> {

}
