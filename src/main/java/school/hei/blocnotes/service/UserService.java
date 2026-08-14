package school.hei.blocnotes.service;

import org.springframework.stereotype.Service;
import school.hei.blocnotes.model.User;
import school.hei.blocnotes.repository.UserRepository;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}
