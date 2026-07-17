package com.dgb.service;

import com.dgb.entity.Dept;

/**
 * @Author 杜光博
 * @Date 2026-07-16 9:51
 * @PackageName:com.dgb.service
 * @ClassName: DeptService
 * @Description: TODO
 * @Version 1.0
 */
public interface DeptService {
    public  Dept get(Integer deptno);
    public boolean login(Dept dept);
}
