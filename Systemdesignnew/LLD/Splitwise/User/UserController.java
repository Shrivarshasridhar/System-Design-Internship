package Systemdesignnew.LLD.Splitwise.User;
import Systemdesignnew.LLD.Splitwise.User.User;
import java.util.HashMap;
import java.util.Map;

public class UserController {
    private final Map<String, User> userMap = new HashMap<>();
    public User addUser(String id, String name){ 
        userMap.putIfAbsent(id, new User(id,name));
        return userMap.get(id);
    }
    public Map<String, User> getAllUsers() {
        return userMap;
    }
}
