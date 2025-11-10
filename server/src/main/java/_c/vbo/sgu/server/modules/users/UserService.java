package _c.vbo.sgu.server.modules.users;

import _c.vbo.sgu.server.config.CustomResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;
import java.util.Optional;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CustomResponse customResponse;

    @Transactional(rollbackFor = Exception.class)
    public ResponseEntity<?> getAllUsers() {
        return customResponse.getJSONResponse(userRepository.findAll());
    }

    @Transactional(rollbackFor = Exception.class)
    public ResponseEntity<?> createUser(User user) {
        User savedUser = userRepository.save(user);
        return customResponse.getJSONResponse(savedUser);
    }

    @Transactional(rollbackFor = Exception.class)
    public ResponseEntity<?> updateUser(Long id, User user) {
        Optional<User> foundUser = userRepository.findById(id);
        if (foundUser.isEmpty()) {
            return customResponse.getBadRequest("Usuario no encontrado"); // User not found
        }
        User existingUser = foundUser.get();
        existingUser.setFullname(user.getFullname());
        existingUser.setEmail(user.getEmail());
        existingUser.setPhoneNumber(user.getPhoneNumber());
        User updatedUser = userRepository.save(existingUser);
        return customResponse.getJSONResponse(updatedUser);
    }

    @Transactional(rollbackFor = Exception.class)
    public ResponseEntity<?> deleteUser(Long id) {
        Optional<User> foundUser = userRepository.findById(id);
        if (foundUser.isEmpty()) {
            return customResponse.getBadRequest("Usuario no encontrado"); // User not found
        }
        userRepository.deleteById(id);
        return customResponse.getOkResponse("Usuario eliminado exitosamente");
    }
}
