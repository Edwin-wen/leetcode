// clang-format off
// ============================================================================
// 2121. 相同元素的间隔之和 - 方法一：哈希表分组 + 递推
// 【算法思路】
// 将数组中值相同的元素下标按升序归入同一个列表 v = [v_0, v_1, ..., v_{m-1}]。
// 先计算相对于第一个下标 v_0 的距离和 val = sum(v) - m * v_0；当基准点从 v_{i-1} 移动到 v_i（差值 delta = v_i - v_{i-1}）时，左侧 i 个点距离各增加 delta，右侧 m - i 个点距离各减少 delta，从而 O(1) 递推得到每个位置的间隔之和。
// 【图示推演】
// 以 arr = [2, 1, 3, 1, 2, 3, 3] 中值为 3 的下标组 v = [2, 5, 6] (m = 3) 为例：
//   初始 (v_0 = 2): val = (2 + 5 + 6) - 3 * 2 = 7  -> ans[2] = 7
//   i = 1 (v_1 = 5): delta = 5 - 2 = 3, val += 1*3 - 2*3 = 4 -> ans[5] = 4
//   i = 2 (v_2 = 6): delta = 6 - 5 = 1, val += 2*1 - 1*1 = 5 -> ans[6] = 5
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为数组 arr 的长度。
// ============================================================================
// clang-format on

class Solution {
    public long[] getDistances(int[] arr) {
        Map<Integer, List<Integer>> d = new HashMap<>();
        int n = arr.length;
        for (int i = 0; i < n; ++i) {
            // 按元素值分组记录所有出现下标（天然有序）
            d.computeIfAbsent(arr[i], k -> new ArrayList<>()).add(i);
        }
        long[] ans = new long[n];
        for (List<Integer> v : d.values()) {
            int m = v.size();
            long val = 0;
            for (int e : v) {
                val += e;
            }
            // 计算组内所有点到首个下标 v.get(0) 的距离之和
            val -= 1L * m * v.get(0);
            for (int i = 0; i < v.size(); ++i) {
                int delta = i >= 1 ? v.get(i) - v.get(i - 1) : 0;
                // 左侧 i 个点距离各增 delta，右侧 m - i 个点距离各减 delta
                val += 1L * i * delta - 1L * (m - i) * delta;
                ans[v.get(i)] = val;
            }
        }
        return ans;
    }
}