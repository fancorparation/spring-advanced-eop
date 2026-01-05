package fan.company.springadvancedeop.service;

import fan.company.springadvancedeop.entity.Users;
import fan.company.springadvancedeop.events.OtpGenerateEvent;
import fan.company.springadvancedeop.mapper.UsersMapper;
import fan.company.springadvancedeop.payload.UserCreateDto;
import fan.company.springadvancedeop.repository.UsersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UsersService {

    private final UsersRepository usersRepository;
    private final UsersMapper usersMapper;
    private final ApplicationEventPublisher publisher;

    @Transactional
    public Users createUsers(UserCreateDto dto) {
        Users users = usersMapper.toEntity(dto);
        Users save = usersRepository.save(users);
        publisher.publishEvent(new OtpGenerateEvent(save));
        return save;
    }

}
