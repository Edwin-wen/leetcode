// clang-format off
// ============================================================================
// 1330. 翻转子数组得到最大的数组值 - 方法一：分类讨论 + 枚举
// 【算法思路】
// 记原数组值为 s = sum(|nums[i] - nums[i+1]|)，翻转一段子数组只会改变其左右边界处的至多两条相邻边。
// 分三种情况讨论：翻转前缀（含首元素）、翻转后缀（含末元素）均可 O(n) 枚举另一端；对于内部翻转，将增量展开为 4 种符号组合 (k1, k2) ∈ {(1,-1),(-1,-1),(-1,1),(1,1)} 下 (a_j - b_j) - (a_i + b_i) 的最大值，线性扫描维护 mx 与 mi 即可。
// 【图示推演】
// 示例: nums = [2, 3, 1, 5, 4]
// 原数组值 s = |2-3|+|3-1|+|1-5|+|5-4| = 1+2+4+1 = 8
// 翻转内部 [3,1,5] -> [2, 5, 1, 3, 4]:
// 边界变化: 去掉 |2-3|=1 与 |5-4|=1，新增 |2-5|=3 与 |3-4|=1 -> 增量 = +2 -> ans = 10
// 【复杂度分析】
// 时间复杂度：O(n)，常数次线性遍历数组。
// 空间复杂度：O(1)，仅使用常数额外变量。
// ============================================================================
// clang-format on

class Solution {
    public int maxValueAfterReverse(int[] nums) {
        int n = nums.length;
        int s = 0;
        for (int i = 0; i < n - 1; ++i) {
            // 计算原数组相邻差绝对值之和 s
            s += Math.abs(nums[i] - nums[i + 1]);
        }
        int ans = s;
        for (int i = 0; i < n - 1; ++i) {
            // 考虑翻转贴着左端点或右端点的子数组
            ans = Math.max(
                ans, s + Math.abs(nums[0] - nums[i + 1]) - Math.abs(nums[i] - nums[i + 1]));
            ans = Math.max(
                ans, s + Math.abs(nums[n - 1] - nums[i]) - Math.abs(nums[i] - nums[i + 1]));
        }
        int[] dirs = {1, -1, -1, 1, 1};
        final int inf = 1 << 30;
        for (int k = 0; k < 4; ++k) {
            int k1 = dirs[k], k2 = dirs[k + 1];
            int mx = -inf, mi = inf;
            for (int i = 0; i < n - 1; ++i) {
                int a = k1 * nums[i] + k2 * nums[i + 1];
                int b = Math.abs(nums[i] - nums[i + 1]);
                // 维护 4 种线性组合下 a-b 的最大值与 a+b 的最小值
                mx = Math.max(mx, a - b);
                mi = Math.min(mi, a + b);
            }
            // 更新内部翻转所能带来的最大数组值
            ans = Math.max(ans, s + Math.max(0, mx - mi));
        }
        return ans;
    }
}