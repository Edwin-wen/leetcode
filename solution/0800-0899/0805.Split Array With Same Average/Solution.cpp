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
public:
    bool splitArraySameAverage(vector<int>& nums) {
        int n = nums.size();
        if (n == 1) return false;
        int s = accumulate(nums.begin(), nums.end(), 0);
        // 缩放并平移每个元素，转化为寻找和为 0 的非空真子集
        for (int& v : nums) v = v * n - s;
        int m = n >> 1;
        unordered_set<int> vis;
        for (int i = 1; i < 1 << m; ++i) {
            int t = 0;
            for (int j = 0; j < m; ++j)
                if (i >> j & 1) t += nums[j];
            if (t == 0) return true;
            // 记录左半部分所有非空子集和，用于与右半部分折半配对
            vis.insert(t);
        }
        for (int i = 1; i < 1 << (n - m); ++i) {
            int t = 0;
            for (int j = 0; j < (n - m); ++j)
                if (i >> j & 1) t += nums[m + j];
            // 排除右半全集（避免与左半全集拼成整个数组），检查 -t 是否在左半出现
            if (t == 0 || (i != (1 << (n - m)) - 1 && vis.count(-t))) return true;
        }
        return false;
    }
};