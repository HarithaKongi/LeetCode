
import java.util.*;

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] arr = new boolean[101];

        for (int bulb : bulbs) {
            arr[bulb] = !arr[bulb];
        }

        List<Integer> result = new ArrayList<>();

        for (int i = 1; i <= 100; i++) {
            if (arr[i]) {
                result.add(i);
            }
        }

        return result;
    }
}
