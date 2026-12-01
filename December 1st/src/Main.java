//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.io.FileReader;
import java.util.HashSet;

void main() throws IOException {
    FileReader fileReader = new FileReader("C:\\Users\\user\\Desktop\\Advent-Of-Code-2026\\Advent of Code, 2026\\December 1st\\src\\input.txt");
    List<String> data = fileReader.readAllLines();
    TreeMap<String, Integer> ids = new TreeMap<>();
    HashSet<String> mostCommonIds = new HashSet<>();
    HashSet<String> leastCommonIds = new HashSet<>();

    for (String line : data) {

        if (ids.containsKey(line)) {
            ids.put(line, ids.get(line) + 1);
        } else {
            ids.put(line, 1);
        }

        // not perfect solution; I need to sort the TreeMap by value (but it does the job for now)
        if (ids.containsKey(line) && ids.get(line) > 5) {
            mostCommonIds.add(line);
        }
    }
    // System.out.println(mostCommonIds);
    for (String line : ids.keySet()) { // again, not perfect solution, but correct answer and a good Java practice
        if (ids.get(line) < 3) {
            leastCommonIds.add(line);
        }
    }
    // System.out.println(leastCommonIds);
}

