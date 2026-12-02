import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws IOException {

        HashMap<Integer, Integer> contraptions = new HashMap<Integer, Integer>();
        ArrayList<Integer> commonIds = new ArrayList<Integer>();
        int result = 1;
        int resultLeast = 1;

        // read input.txt file
        List<Integer> ids = Files.readAllLines(Path.of("input.txt"))
        .stream()
        .map(Integer::parseInt)
        .toList();

        for(int id : ids) {
            if(contraptions.containsKey(id)) {
                contraptions.put(id, contraptions.get(id) + 1);
        } else {
            contraptions.put(id, 1);
        }
        }

        // sort from descending order [{}, {}, {}]
        List<Map.Entry<Integer, Integer>> sortedIds = new ArrayList<>(contraptions.entrySet());
        sortedIds.sort((a, b) -> b.getValue().compareTo(a.getValue()));

        for(int i = 0; i < 3; i++) { commonIds.add(sortedIds.get(i).getKey()); }

        for (int id : commonIds) { result *= id; }

        System.out.println(result);


        // part 2

        List<Integer> leastCommonIds= sortedIds.subList(
        sortedIds.size() - 3,
        sortedIds.size()
        ).stream()
        .map(Map.Entry::getKey)
        .toList();

        for(int id : leastCommonIds) { resultLeast *= id; }

        System.out.println(resultLeast);
    }
}