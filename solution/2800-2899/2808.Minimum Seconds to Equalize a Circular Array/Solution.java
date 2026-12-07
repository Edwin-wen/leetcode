// clang-format off
// ============================================================================
// 2808. 使循环数组所有元素相等的最少秒数 - 方法一：枚举
//
// 【算法思路】
// 最终全部相等的值必然是原数组中出现过的某个元素 x。每秒每个 x 可向左右各扩散一格。
// 用哈希表 d 记录每种值 x 在数组中出现的所有下标列表 idx。在循环数组中，相邻两个 x 之间的最大间距 t 为所有 idx[i] - idx[i-1] 与首尾跨环间距 idx[0] + n - idx[m-1] 的最大值。
// 将整段间距填满需要 floor(t / 2) 秒，枚举所有不同元素取 floor(t / 2) 的最小值即为答案。
//
// 【图示推演】
// nums = [2, 1, 3, 3, 2], n = 5
// d[2] = [0, 4]: 间距 4-0=4, 跨环 0+5-4=1 -> t=4 -> 耗时 4//2 = 2
// d[1] = [1]   : 跨环 1+5-1=5            -> t=5 -> 耗时 5//2 = 2
// d[3] = [2, 3]: 间距 3-2=1, 跨环 2+5-3=4 -> t=4 -> 耗时 4//2 = 2
// 三者取最小值，答案为 2
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为数组长度。
// ============================================================================
// clang-format on

class Solution {
    public int minimumSeconds(List<Integer> nums) {
        Map<Integer, List<Integer>> d = new HashMap<>();
        int n = nums.size();
        for (int i = 0; i < n; ++i) {
            // 按元素值分组记录所有出现下标
            d.computeIfAbsent(nums.get(i), k -> new ArrayList<>()).add(i);
        }
        int ans = 1 << 30;
        for (List<Integer> idx : d.values()) {
            int m = idx.size();
            // 计算首尾相接的跨环间距作为初始最大间距
            int t = idx.get(0) + n - idx.get(m - 1);
            for (int i = 1; i < m; ++i) {
                t = Math.max(t, idx.get(i) - idx.get(i - 1));
            }
            // 双向同时扩散，填满最大间距 t 需 t / 2 秒
            ans = Math.min(ans, t / 2);
        }
        return ans;
    }
}