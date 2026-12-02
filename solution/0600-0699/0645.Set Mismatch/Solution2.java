// clang-format off
// ============================================================================
// 645. 错误的集合 - 方法二：哈希表计数
//
// 【算法思路】
// 使用哈希表 cnt 统计数组 nums 中每个数字出现的次数。
// 随后依次枚举完整集合中的每个数字 x ∈ [1, n]：若 cnt[x] == 2，说明 x 是重复出现的数字，填入 ans[0]；若 cnt[x] == 0，说明 x 是缺失的数字，填入 ans[1]。
// 该方法逻辑直观，只需两次线性扫描即可定位重复值与缺失值。
//
// 【图示推演】
// 示例：nums = [1, 2, 2, 4], n = 4
// 统计频次：cnt = {1: 1, 2: 2, 4: 1}
// 枚举 x=1 -> cnt=1；x=2 -> cnt=2 (ans[0]=2)；x=3 -> cnt=0 (ans[1]=3)；x=4 -> cnt=1
// 返回结果 [2, 3]
//
// 【复杂度分析】
// - 时间复杂度：O(n)，统计频次与枚举 1..n 各需线性时间。
// - 空间复杂度：O(n)，哈希表需存储最多 n - 1 个不同键的计数。
// ============================================================================
// clang-format on

class Solution {
    public int[] findErrorNums(int[] nums) {
        int n = nums.length;
        Map<Integer, Integer> cnt = new HashMap<>(n);
        // 统计 nums 中每个数值出现的次数
        for (int x : nums) {
            cnt.merge(x, 1, Integer::sum);
        }
        int[] ans = new int[2];
        // 遍历 1..n，分别记录次数为 2 的重复值和次数为 0 的缺失值
        for (int x = 1; x <= n; ++x) {
            int t = cnt.getOrDefault(x, 0);
            if (t == 2) {
                ans[0] = x;
            } else if (t == 0) {
                ans[1] = x;
            }
        }
        // 返回结果数组
        return ans;
    }
}