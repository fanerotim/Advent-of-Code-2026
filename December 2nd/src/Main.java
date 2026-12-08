//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.io.FileReader;

void main() throws IOException {
    FileReader fileReader = new FileReader("C:\\Users\\user\\Desktop\\Advent-Of-Code-2026\\Advent of Code, 2026\\December 2nd\\src\\input.txt");
    String data = fileReader.readAllAsString();

    int distance = 0;
    //The waypoints appear in a repeating pattern of six colors:
    // red (r),
    // orange (o),
    // yellow (y),
    // green (g),
    // blue (b),
    // and violet (v).
    String waypoints = "roygbv";
    int prevIndex = 99;

    for (char i = 0; i < data.length(); i++) {
        char letter = data.charAt(i);
        int currentIndex = waypoints.indexOf(letter);

        if (prevIndex == 99) {
            distance += currentIndex;
            prevIndex = currentIndex;
            continue;
        }

        if (currentIndex > prevIndex) {
            distance += currentIndex - prevIndex;
        } else if (currentIndex == prevIndex) {
            distance += waypoints.length();
        } else {
            distance += waypoints.length() - (prevIndex - currentIndex);
        }
        prevIndex = currentIndex;

    System.out.println(distance);
}
}

