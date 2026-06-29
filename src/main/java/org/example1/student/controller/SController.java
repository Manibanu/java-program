package org.example1.student.controller;

import org.example1.student.Entity.stu_Entity;
import org.example1.student.Service.SStu;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController

public class SController {
    
@Autowired
private SStu ser;

@PostMapping("/store")
public stu_Entity store(@RequestBody stu_Entity s){
    return ser.storeData(s);
}

@GetMapping("/getall")
public List<stu_Entity> getAll(){
    return ser.getAll();
}
}


