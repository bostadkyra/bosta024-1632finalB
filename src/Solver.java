public class Solver{
    public static final long TARGET = 2000;

    private final int[] d;
    private final char[] ops; // op[i] sits between d[i] and d[i+1]
    private final TestCase tc;

    public Solver(TestCase tc){
        this.tc = tc;
        this.d = new int[tc.digits.length()];
        for (int i = 0; i < d.length; i++){
            d[i] = tc.digits.charAt(i) - '0'; //-'0' removes the offset from the underlying character's code so its actual int value is represented
        }
        this.ops = new char[Math.max(0, d.length - 1)]; //number of gaps will always be one less than number of digits
    }

    public void solve(){
        if (d.length == 0) return;
        search(1,0);//index of next digit to place is 1 and index where the current number begins is 0
    }

    private void search(int pos, int numStart){
        if (pos == d.length){
            if (evaluate() == TARGET){
                tc.solutions.add(render());
            }
            return;
        }

        if (d[numStart] != 0){
            ops[pos - 1] = ' ';
            search(pos+1, numStart);
        }

        for (char op : new char[]{'+','-','*'}){ //instantiates char array with last 3 operator choices and iterates over it
            ops[pos - 1] = op;
            search(pos + 1, pos); //changes numStart to pos
        }
    }

    private long evaluate(){
        long total = 0;
        long term = 0;
        long num = d[0];
        char op = '+';

        for (int i = 1; i <= d.length; i++){
            if (i == d.length || ops[i-1] != ' '){ // || is inclusive OR
                if (op == '*'){
                    term *= num;
                } else{
                    total += term;
                    if (op == '-'){
                        term = -num;
                    } else{
                        term = num;
                    }
                }
                if (i < d.length){
                    op = ops[i - 1];
                    num = d[i];
                }
            } else{
                num = num * 10 + d[i]; //*10 makes it so if you had 1, 2 it would combine to be 12 rather than 3
            }
        }
        return total + term;
    }

    private String render(){
        StringBuilder sb = new StringBuilder();
        sb.append(d[0]);
        for (int i = 1; i < d.length; i++){
            if (ops[i-1] != ' '){
                sb.append(ops[i - 1]);
            }
            sb.append(d[i]);
        }
        return sb.append('=').toString(); //.toString converts StringBuilder to String
    }
}
