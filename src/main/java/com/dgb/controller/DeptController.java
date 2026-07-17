package com.dgb.controller;

import com.dgb.entity.Dept;
import com.dgb.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @Author 杜光博
 * @Date 2026-07-16 9:53
 * @PackageName:com.dgb.controller
 * @ClassName: DeptController
 * @Description: TODO
 * @Version 1.0
 */
@RestController
public class DeptController {
    @Autowired
    private DeptService deptService;
    @GetMapping("/java155")
    public Dept getDept(Integer deptno){
        Dept dept = deptService.get(deptno);
        return dept;
    }

    @PostMapping("/login")
// 路径变量绑定到Dept对象
    public String getDengLu(@RequestBody Dept dept){
//        Dept dept = new Dept();
//        dept.setDeptno(deptno);
//        dept.setDname(dname);
        System.out.println(dept);
        boolean login = deptService.login(dept);
        String s = "null";
        if (login){
            s = "success";
        }
        return s;
    }
}
