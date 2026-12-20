
import java.util.*;

class Solution {

    HashMap<Integer, Integer> map;
    Random rand;
    int bound;

    public Solution(int n, int[] blacklist) {

        bound = n - blacklist.length;

        map = new HashMap<>();
        rand = new Random();

        HashSet<Integer> blocked = new HashSet<>();

        for (int b : blacklist) {
            blocked.add(b);
        }

        int last = n - 1;

        for (int b : blacklist) {

            if (b < bound) {

                while (blocked.contains(last)) {
                    last--;
                }

                map.put(b, last);
                last--;
            }
        }
    }

    public int pick() {

        int random = rand.nextInt(bound);

        return map.getOrDefault(random, random);
    }
}
