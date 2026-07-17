package com.dgb.mapper;

import com.dgb.entity.Dept;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

/**
 * @Author 杜光博
 * @Date 2026-07-16 9:49
 * @PackageName:com.dgb.mapper
 * @ClassName: DeptDao
 * @Description: TODO
 * @Version 1.0
 */
@Mapper
public interface DeptMapper {
    @Select("select * from dept where deptno = #{deptno}")
    public Dept getDeptBynum(Integer deptno);


}
