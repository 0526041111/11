import org.junit.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class TestAll {

    @Test
    public void testPwd(){
        BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        String pwd="123456";
        String encode = passwordEncoder.encode(pwd);
        System.out.println(encode);
        boolean flag =
                passwordEncoder.matches(pwd,encode);
        System.out.println(flag);
    }
}
