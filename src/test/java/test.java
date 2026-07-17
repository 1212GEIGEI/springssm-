import com.dgb.entity.Dept;
import com.dgb.service.impl.DeptServiceImpl;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.stereotype.Component;

/**
 * @Author 杜光博
 * @Date 2026-07-16 19:15
 * @PackageName:PACKAGE_NAME
 * @ClassName: test
 * @Description: TODO
 * @Version 1.0
 */
@Component

public class test {
    public static void main(String[] args) {
        DeptServiceImpl deptService = new DeptServiceImpl();

        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        DeptServiceImpl deptServiceImpl = context.getBean("deptServiceImpl", DeptServiceImpl.class);

        Dept dept = new Dept(10,"ACCOUNTIN","NEW YORK");
        boolean login = deptServiceImpl.login(dept);
        System.out.println(login);
    }
}
