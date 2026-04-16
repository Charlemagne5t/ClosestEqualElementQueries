import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    public List<Integer> solveQueries(int[] nums, int[] queries) {
        List<Integer> res = new ArrayList<>();
        Map<Integer, List<Integer>> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            List<Integer> list = map.getOrDefault(nums[i], new ArrayList<>());
            list.add(i);
            map.put(nums[i], list);
        }

        for (int i = 0; i < queries.length; i++) {
            int curInd = queries[i];
            int curVal = nums[curInd];
            List<Integer> list = map.get(curVal);
            if (list.size() == 1) {
                res.add(-1);
            } else {
                int ind = -1;
                int l = 0;
                int r = list.size() - 1;
                int m;
                while (l <= r) {
                    m = l + (r - l) / 2;
                    if (list.get(m) == curInd) {
                        ind = m;
                        break;
                    } else if (list.get(m) > curInd) {
                        r = m - 1;
                    } else {
                        l = m + 1;
                    }
                }
                if (ind == 0) {
                    res.add(Math.min(list.get(1) - list.get(0), list.get(0) + nums.length - list.get(list.size() - 1)));
                } else if (ind == list.size() - 1) {
                    res.add(Math.min(list.get(list.size() - 1) - list.get(list.size() - 2), nums.length - list.get(list.size() - 1) + list.get(0)));
                } else {
                    res.add(Math.min(list.get(ind) - list.get(ind - 1), list.get(ind + 1) - list.get(ind)));
                }


            }
        }

        return res;
    }
}