// clang-format off
// ============================================================================
// 2453. 摧毁一系列目标 - 方法一：取模 + 枚举
//
// 【算法思路】
// 输入种子 nums[i] 可摧毁所有形如 nums[i] + c * space (c >= 0) 的目标，这些目标与 nums[i] 关于 space 同余且不小于 nums[i]。
// 为摧毁同一余数类中的全部目标，必然选择该余数类中最小的数作为种子。因此先用哈希表 cnt 统计每个余数 v % space 的出现次数。
// 再遍历数组，维护最大频次 mx 及对应的最小元素值 ans：当 cnt[v % space] > mx，或频次相等且 v < ans 时更新。
//
// 【图示推演】
// 示例：nums = [3, 7, 8, 1, 1, 5], space = 2
// 按 v % 2 分组计数: 余1 -> {3, 7, 1, 1, 5} (频次 5); 余0 -> {8} (频次 1)
// 最大频次为 5（余数 1 类），该类中最小元素为 1 -> 返回 1
//
// 【复杂度分析】
// - 时间复杂度：O(n)，两次线性遍历数组，其中 n 为 nums 长度。
// - 空间复杂度：O(n)，哈希表最多存储 min(n, space) 个余数键。
// ============================================================================
// clang-format on

class Solution {
    public int destroyTargets(int[] nums, int space) {
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int v : nums) {
            v %= space;
            // 统计每个余数 v % space 对应的同余类大小
            cnt.put(v, cnt.getOrDefault(v, 0) + 1);
        }
        int ans = 0, mx = 0;
        for (int v : nums) {
            int t = cnt.get(v % space);
            // 维护最大同余类大小及并列时的最小种子值
            if (t > mx || (t == mx && v < ans)) {
                ans = v;
                mx = t;
            }
        }
        // 返回最优种子
        return ans;
    }
}