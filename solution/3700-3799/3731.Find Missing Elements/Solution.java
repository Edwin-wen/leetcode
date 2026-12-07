// clang-format off
// ============================================================================
// 3731. 找出缺失的元素 - 方法一：哈希表
//
// 【算法思路】
// 数组中的最小值 mn 与最大值 mx 确定了原本完整的连续整数范围 [mn, mx]。
// 先遍历 nums 求出 mn、mx 并将所有元素存入哈希集合 s，
// 再按升序枚举区间 (mn, mx) 内的每个整数，将不在集合 s 中的整数依次加入结果列表。
//
// 【图示推演】
// 以 nums = [1, 4, 2, 5] 为例：
// 1. 遍历数组得 mn = 1, mx = 5, 集合 s = {1, 2, 4, 5}。
// 2. 枚举 x in [2, 3, 4]：
//    x = 2 在 s 中；x = 3 不在 s 中 -> 加入 ans；x = 4 在 s 中。
// 3. 返回 [3]。
//
// 【复杂度分析】
// 时间复杂度：O(n + (mx - mn))，其中 n 为数组长度，值域不超过 100。
// 空间复杂度：O(n)，哈希集合存储数组元素。
// ============================================================================
// clang-format on

class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        int mn = 100, mx = 0;
        Set<Integer> s = new HashSet<>();
        // 遍历求极值并将所有元素加入哈希集合
        for (int x : nums) {
            mn = Math.min(mn, x);
            mx = Math.max(mx, x);
            s.add(x);
        }
        List<Integer> ans = new ArrayList<>();
        // 按升序检查区间 (mn, mx) 内的每个整数
        for (int x = mn + 1; x < mx; ++x) {
            // 集合中不存在的整数即为缺失元素
            if (!s.contains(x)) {
                ans.add(x);
            }
        }
        return ans;
    }
}
