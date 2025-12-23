package Systemdesignnew.LLD.Splitwise.Balance;
import Systemdesignnew.LLD.Splitwise.User.User;
import java.util.HashMap;
import java.util.Map;
public class BalanceSheetController {
    private final Map<String,Map<String,Balance>> sheet=new HashMap<>();
     
     public void addTransaction(String from,String to,double amount){
        sheet.putIfAbsent(from,new HashMap<>());
        sheet.putIfAbsent(to,new HashMap<>());
        sheet.get(from).putIfAbsent(to,new Balance());
        sheet.get(to).putIfAbsent(from,new Balance());
        sheet.get(from).get(to).getBack+=amount; 
        sheet.get(to).get(from).owe+=amount;
     } 
    public void showUserBalance(User user, Map<String, User> userMap) {

    String userId = user.getId();

    System.out.println(user.getName() + " OWES:");
    boolean owes = false;

    for (Map.Entry<String, Balance> e :
            sheet.getOrDefault(userId, Map.of()).entrySet()) {

        double net = e.getValue().owe - e.getValue().getBack;

        if (net > 0) {
            String toUserName = userMap.get(e.getKey()).getName();
            System.out.println(" - " + toUserName + " : " + net);
            owes = true;
        }
    }

    if (!owes) {
        System.out.println("x : 0");
    }

    System.out.println("\n" + user.getName() + " GETS BACK:");
    boolean gets = false;

    for (Map.Entry<String, Balance> e :
            sheet.getOrDefault(userId, Map.of()).entrySet()) {

        double net = e.getValue().getBack - e.getValue().owe;

        if (net > 0) {
            String toUserName = userMap.get(e.getKey()).getName();
            System.out.println(" - " + toUserName + " : " + net);
            gets = true;
        }
    }

    if (!gets) {
        System.out.println("x : 0");
    }
}

}
