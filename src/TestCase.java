import java.util.ArrayList;
import java.util.List;

public class TestCase {
    //all attributes listed as final as they should not be able to change
    public final int number;
    public final String digits;
    public final List<String> solutions = new ArrayList<>(); //listing as final because you cannot assign this variable to a different list
                                                            //can still add to the list, but pointer cannot be reassigned

    public TestCase(int number, String digits){
        this.number = number;
        this.digits = digits;
    }
}
