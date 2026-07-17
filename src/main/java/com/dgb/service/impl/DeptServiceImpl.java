package com.dgb.service.impl;

import com.dgb.entity.Dept;
import com.dgb.mapper.DeptMapper;
import com.dgb.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @Author 杜光博
 * @Date 2026-07-16 9:51
 * @PackageName:com.dgb.service.impl
 * @ClassName: DeptServiceImpl
 * @Description: TODO
 * @Version 1.0
 */
@Service
public class DeptServiceImpl implements DeptService {
    @Autowired
    DeptMapper deptMapper;

    @Override
    public boolean login(Dept dept) {
        boolean bool = false;
        Dept deptBynum = deptMapper.getDeptBynum(dept.getDeptno());
        if(deptBynum != null){
            if (dept.getDname().equals(deptBynum.getDname())){
                bool = true;
            }
        }
        return bool;
    }

    @Override
    public Dept get(Integer deptno) {
        return deptMapper.getDeptBynum(deptno);
    }
}
