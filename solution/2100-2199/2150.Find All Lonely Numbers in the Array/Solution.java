// clang-format off
// ============================================================================
// 2150. 找出数组中的所有孤独数字 - 方法一：哈希表
//
// 【算法思路】
// 孤独数字需同时满足三个条件：自身出现次数恰好为 1，且 x - 1 与 x + 1 均未在数组中出现。
// 先用哈希表 cnt 统计每个数字的出现频次，再遍历哈希表，筛选出 v == 1 且 cnt 中不含 x - 1 和 x + 1 的键加入结果。
//
// 【图示推演】
// 以 nums = [10, 6, 5, 8] 为例：
//   频次表 cnt = {10:1, 6:1, 5:1, 8:1}
//   检查 10: cnt[10]=1, 9不在, 11不在 -> 孤独数字 (✓)
//   检查  6: cnt[6]=1,  5在           -> 非孤独   (✗)
//   检查  5: cnt[5]=1,  6在           -> 非孤独   (✗)
//   检查  8: cnt[8]=1,  7不在, 9不在  -> 孤独数字 (✓)
//   返回 [10, 8]
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为数组 nums 的长度，统计频次与筛选各需 O(n)。
// - 空间复杂度：O(n)，哈希表最多存储 n 个不同元素。
// ============================================================================
// clang-format on

class Solution {
    public List<Integer> findLonely(int[] nums) {
        // 使用 HashMap 统计各元素出现次数
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int x : nums) {
            cnt.merge(x, 1, Integer::sum);
        }
        List<Integer> ans = new ArrayList<>();
        for (var e : cnt.entrySet()) {
            int x = e.getKey(), v = e.getValue();
            // 检查频次为 1 且哈希表中不包含 x-1 与 x+1
            if (v == 1 && !cnt.containsKey(x - 1) && !cnt.containsKey(x + 1)) {
                // 将符合条件的孤独数字加入结果列表
                ans.add(x);
            }
        }
        return ans;
    }
}