package Systemdesignnew.LLD.Splitwise.Expense.Split;

public class SplitStrategyFactory {
    public static SplitStrategy getStrategy(SplitType splitType){
        switch(splitType){
            case EQUAL:
                return new EqualSplitStrategy();
            case UNEQUAL:
                return new UnequalSplitStrategy();
            case PERCENTAGE:
                return new PercentageSplitStrategy();
            default:
                throw new IllegalArgumentException("Invalid split type");
        }
    }
}
