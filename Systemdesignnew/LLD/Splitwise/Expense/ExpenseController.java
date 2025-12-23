package Systemdesignnew.LLD.Splitwise.Expense;

import Systemdesignnew.LLD.Splitwise.Balance.BalanceSheetController;
import Systemdesignnew.LLD.Splitwise.Expense.Split.Split;
import Systemdesignnew.LLD.Splitwise.Expense.Split.SplitStrategy;
import Systemdesignnew.LLD.Splitwise.User.User;
import java.util.List;
public class ExpenseController {
    private final BalanceSheetController balanceSheet;
    public ExpenseController(BalanceSheetController balanceSheet) {
        this.balanceSheet = balanceSheet;
    }
    public void addExpense(
        double amount,
        User paidBy,
        List<Split> splits,
        SplitStrategy strategy
    ){
        strategy.calculate(amount, splits);
        for(Split s : splits){
            if(!s.getUser().getId().equals(paidBy.getId())){
                balanceSheet.addTransaction(s.getUser().getName(), paidBy.getId(), s.getAmount());
            }
        }
        
    }
}
