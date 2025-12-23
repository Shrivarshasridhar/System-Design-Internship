package Systemdesignnew.LLD.Splitwise;

import Systemdesignnew.LLD.Splitwise.Balance.BalanceSheetController;
import Systemdesignnew.LLD.Splitwise.User.User;
import java.util.HashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        User u1 = new User("U1", "Varsha");
        User u2 = new User("U2", "Harsh");
        User u3 = new User("U3", "Vedha");

        Map<String, User> userMap = new HashMap<>();
        userMap.put(u1.getId(), u1);
        userMap.put(u2.getId(), u2);
        userMap.put(u3.getId(), u3);

        BalanceSheetController balanceController = new BalanceSheetController();

        balanceController.addTransaction("U1", "U2", 200);
        balanceController.addTransaction("U2", "U3", 150);
        balanceController.addTransaction("U3", "U1", 100);

        balanceController.showUserBalance(u1, userMap);
        System.out.println();
        balanceController.showUserBalance(u2, userMap);
        System.out.println();
        balanceController.showUserBalance(u3, userMap);
    }
}
