// clang-format off
// ============================================================================
// 805. 数组的均值分割 - 方法一：折半搜索 + 二进制枚举
// 【算法思路】
// 设数组总和为 s、长度为 n。若能拆成两个平均值相同的非空子集，则必存在非空真子集 A 满足 sum(A)/|A| = s/n。
// 为避免浮点精度误差，将每个元素变换为 nums[i] = nums[i] * n - s，此时总和为 0，问题等价于：是否存在非空真子集的元素和为 0。
// 由于 n <= 30，采用折半搜索（Meet in the Middle）：先二进制枚举左半部分 [0, m) 的所有非空子集和，若为 0 直接返回 true，否则存入哈希集合 vis；再枚举右半部分 [m, n) 的所有非空子集和 t，若 t == 0 或（非右半全集且 -t 在 vis 中），则找到合法真子集返回 true。
// 【图示推演】
// 以 nums = [1, 2, 3, 4], n = 4, s = 10 为例：
//   变换 v*4 - 10: [-6, -2, 2, 6]，拆分为左半 [-6, -2] 与右半 [2, 6]
//   左半非空子集和: vis = {-6, -2, -8}
//   右半枚举: 子集 {2} 和 t=2，非右半全集且 -2 在 vis 中 -> 组合 {-2, 2} 和为 0，返回 true。
// 【复杂度分析】
// 时间复杂度：O(n * 2^(n/2))，左右两半各枚举 2^(n/2) 个子集，每个子集求和 O(n)。
// 空间复杂度：O(2^(n/2))，哈希集合 vis 最多存储左半部分的 2^(n/2) - 1 个子集和。
// ============================================================================
// clang-format on

class Solution {
    public boolean splitArraySameAverage(int[] nums) {
        int n = nums.length;
        if (n == 1) {
            return false;
        }
        int s = Arrays.stream(nums).sum();
        for (int i = 0; i < n; ++i) {
            // 每个元素变为 v*n - s，消除浮点运算并转化为零和真子集问题
            nums[i] = nums[i] * n - s;
        }
        int m = n >> 1;
        Set<Integer> vis = new HashSet<>();
        for (int i = 1; i < 1 << m; ++i) {
            int t = 0;
            for (int j = 0; j < m; ++j) {
                if (((i >> j) & 1) == 1) {
                    t += nums[j];
                }
            }
            if (t == 0) {
                return true;
            }
            // 保存左半部分所有非空子集和到哈希集合
            vis.add(t);
        }
        for (int i = 1; i < 1 << (n - m); ++i) {
            int t = 0;
            for (int j = 0; j < (n - m); ++j) {
                if (((i >> j) & 1) == 1) {
                    t += nums[m + j];
                }
            }
            // 排除右半全集以防拼成原数组全集，查询 -t 是否存在于左半
            if (t == 0 || (i != (1 << (n - m)) - 1) && vis.contains(-t)) {
                return true;
            }
        }
        return false;
    }
}