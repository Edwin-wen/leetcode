// clang-format off
// ============================================================================
// 2248. 多个数组求交集 - 方法二：边计数边收集 + 排序
// 【算法思路】
// 遍历每个子数组并累加元素出现次数 cnt[x]，由于单个子数组内无重复元素，当 cnt[x] 恰好达到 nums.length 时立即将 x 加入答案列表。
// 这样无需再次扫描整个值域数组，最后只需对结果列表升序排序即可。
// 【图示推演】
// 以 nums = [[3,1,2,4,5], [1,2,3,4], [3,4,5,6]] (共 3 个数组) 为例：
// 遍历第 3 个数组时：cnt[3] 达到 3 -> 加入 3；cnt[4] 达到 3 -> 加入 4
// 对结果列表升序排序 -> 返回 [3, 4]。
// 【复杂度分析】
// 时间复杂度：O(N + k log k)，其中 N 为元素总数，k 为交集大小。
// 空间复杂度：O(N) 或 O(U)，用于存储频次映射表。
// ============================================================================
// clang-format on

class Solution {
    public List<Integer> intersection(int[][] nums) {
        Map<Integer, Integer> cnt = new HashMap<>();
        List<Integer> ans = new ArrayList<>();
        for (var arr : nums) {
            for (int x : arr) {
                // 累加频次，一旦达到子数组总数即加入结果列表
                if (cnt.merge(x, 1, Integer::sum) == nums.length) {
                    ans.add(x);
                }
            }
        }
        // 对交集结果升序排序
        Collections.sort(ans);
        return ans;
    }
}