package pw.gmvr.service;

import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pw.gmvr.database.OutboxMessage;
import pw.gmvr.database.User;
import pw.gmvr.dto.UserDto;
import pw.gmvr.exception.UserAlreadyExistException;
import pw.gmvr.repository.OutboxRepository;
import pw.gmvr.repository.UserRepository;

@Service
public class UserService {
    @Autowired
    UserRepository userRepository;

    @Autowired
    OutboxRepository outboxRepository;

    public User signUp(UserDto userDto) throws UserAlreadyExistException {
        User user = userRepository.getUserByLogin(userDto.login());

        if (user != null) {
            throw new UserAlreadyExistException(userDto.login());
        }

        return createUser(userDto);
    }

    @Transactional
    public User createUser(UserDto userDto) {
        outboxRepository.save(new OutboxMessage(userDto.login()));
        return userRepository.save(new User(userDto));
    }
}
