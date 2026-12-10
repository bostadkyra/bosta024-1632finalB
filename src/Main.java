import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the input file name: ");
        String fileName = scanner.nextLine().trim();

        List<TestCase> cases = new ArrayList<>();
        try (BufferedReader in = new BufferedReader(new FileReader(fileName))){
            String line;
            int count = 0;
            while ((line = in.readLine()) != null){
                line = line.trim();
                if (line.isEmpty()){
                    continue;
                }
                if (line.equals("=")){
                    break;
                }
                String digits = line.replaceAll("[^0-9]", "");//replaces every character that is not 0 through 9 with "" which removes it
                cases.add(new TestCase(++count, digits)); //++count adds 1 to count first, then passes the new value to TestCase()
            }
        } catch (FileNotFoundException e){
            System.out.println("File not found: " + fileName);
            return;
        }

        for (TestCase tc : cases){
            new Solver(tc).solve();
            System.out.println("Problem " + tc.number);
            if (tc.solutions.isEmpty()){
                System.out.println("  IMPOSSIBLE");
            } else{
                for (String s : tc.solutions){
                    System.out.println("  " + s);
                }
            }
        }
    }
}
