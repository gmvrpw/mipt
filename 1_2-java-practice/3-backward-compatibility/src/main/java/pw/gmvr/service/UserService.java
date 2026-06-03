package pw.gmvr.service;

import org.apache.commons.lang3.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pw.gmvr.database.User;
import pw.gmvr.repository.UserRepository;

import java.util.ArrayList;
import java.util.Objects;
import java.util.stream.Stream;

@Service
public class UserService {
    @Autowired
    UserRepository userRepository;

    public String neutralRegex = ".*";
    public Integer minAge = -1;
    public Integer maxAge = 10000;

    public Long getCountOfUsers() {
        return userRepository.count();
    }

    public ArrayList<User> getAllUsers() {
        return userRepository.getAllUsers();
    }

    public ArrayList<User> getUsersByLikeStringOrAll(String likeString) {
        if (likeString == null) {
            return getAllUsers();
        }
        return userRepository.findByLoginLike(likeString);
    }

    public ArrayList<User> getUserByRegExpAndLastNameAndAgeOrAll(String regex, String lastName, Integer ageStarts, Integer ageEnds) {
        if (ObjectUtils.allNull(regex, lastName, ageStarts, ageEnds)) {
            return getAllUsers();
        }
        if (regex == null) regex = neutralRegex;
        if (ageStarts == null) ageStarts = minAge;
        if (ageStarts == null) ageEnds = maxAge;

        if (lastName == null) {
            userRepository.findByLoginMatchesRegexAndAgeBetween(regex, ageStarts, ageEnds);
        } else {
            userRepository.findByLoginMatchesRegexAndLastNameAndAgeBetween(regex, lastName, ageStarts, ageEnds);
        }
        return new ArrayList<User>();
    }
}
