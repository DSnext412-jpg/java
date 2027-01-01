import java.util.ArrayList;
import java.util.List;

class Concept50 {
    static List<String> solve(int disks, char source, char auxiliary, char destination) {
        if (disks < 0) throw new IllegalArgumentException("Disk count cannot be negative");
        List<String> moves = new ArrayList<String>();
        moveDisks(disks, source, auxiliary, destination, moves);
        return moves;
    }

    private static void moveDisks(int disks, char source, char auxiliary, char destination, List<String> moves) {
        if (disks == 0) return;
        moveDisks(disks - 1, source, destination, auxiliary, moves);
        moves.add("Move disk " + disks + " from " + source + " to " + destination);
        moveDisks(disks - 1, auxiliary, source, destination, moves);
    }

    public static void main(String[] args) {
        List<String> moves = solve(3, 'A', 'B', 'C');
        for (String move : moves) System.out.println(move);
        System.out.println("Total moves: " + moves.size());
    }
}
