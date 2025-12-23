package Systemdesignnew.LLD.Splitwise.Expense.Split;
import Systemdesignnew.LLD.Splitwise.User.User;
public class PercentageSplit extends Split {
    private final double percentage;
    public PercentageSplit(User user, double percentage) {
        super(user);
        this.percentage = percentage;
    }
    public double getPercentage() {
        return percentage;
    }
    
}
