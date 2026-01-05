package fan.company.springadvancedeop.service;

import fan.company.springadvancedeop.entity.Users;
import org.springframework.stereotype.Service;
import java.util.UUID;


@Service
public class OtpGenerate {

    public Users otpGenerate(Users users) {
        users.setOtp(UUID.randomUUID().toString());
        return users;
    }
}
