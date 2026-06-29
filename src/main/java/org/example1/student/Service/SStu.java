package org.example1.student.Service;

import org.example1.student.Entity.stu_Entity;
import org.example1.student.repo.STURepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SStu {

    @Autowired
    private STURepo repo;

public stu_Entity storeData(stu_Entity s){
    if(s.getAge()>0){
        return repo.save(s);
    }

    return null;

}
public List<stu_Entity> getAll(){
    return repo.findAll();
}
}
