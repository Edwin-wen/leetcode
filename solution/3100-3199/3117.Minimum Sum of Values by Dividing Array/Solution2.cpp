// clang-format off
// ============================================================================
// 3117. 划分数组得到最小的值之和 - 方法二：滚动哈希表动态规划
// 【题目描述】
// 给你两个数组 nums 和 andValues，长度分别为 n 和 m。
//
// 数组的 值 等于该数组的 最后一个 元素。
//
// 你需要将 nums 划分为 m 个 不相交的连续 子数组，对于第 i^th 个子数组 [l_i, r_i]，子数组元素的按位 AND 运算结果等于 andValues[i]，换句话说，对所有的 1 <= i <= m，nums[l_i] & nums[l_i + 1] & ... & nums[r_i] == andValues[i] ，其中 & 表示按位 AND 运算符。
//
// 返回将 nums 划分为 m 个子数组所能得到的可能的 最小 子数组 值 之和。如果无法完成这样的划分，则返回 -1 。
//
// 示例 1：
//
// 输入： nums = [1,4,3,3,2], andValues = [0,3,3,2]
//
// 输出： 12
//
// 解释：
//
// 唯一可能的划分方法为：
//
// - [1,4] 因为 1 & 4 == 0
//
// - [3] 因为单元素子数组的按位 AND 结果就是该元素本身
//
// - [3] 因为单元素子数组的按位 AND 结果就是该元素本身
//
// - [2] 因为单元素子数组的按位 AND 结果就是该元素本身
//
// 这些子数组的值之和为 4 + 3 + 3 + 2 = 12
//
// 示例 2：
//
// 输入： nums = [2,3,5,7,7,7,5], andValues = [0,7,5]
//
// 输出： 17
//
// 解释：
//
// 划分 nums 的三种方式为：
//
// - [[2,3,5],[7,7,7],[5]] 其中子数组的值之和为 5 + 7 + 5 = 17
//
// - [[2,3,5,7],[7,7],[5]] 其中子数组的值之和为 7 + 7 + 5 = 19
//
// - [[2,3,5,7,7],[7],[5]] 其中子数组的值之和为 7 + 7 + 5 = 19
//
// 子数组值之和的最小可能值为 17
//
// 示例 3：
//
// 输入： nums = [1,2,3,4], andValues = [2]
//
// 输出： -1
//
// 解释：
//
// 整个数组 nums 的按位 AND 结果为 0。由于无法将 nums 划分为单个子数组使得元素的按位 AND 结果为 2，因此返回 -1。
//
// 提示：
//
// - 1 <= n == nums.length <= 10^4
//
// - 1 <= m == andValues.length <= min(n, 10)
//
// - 1 <= nums[i] < 10^5
//
// - 0 <= andValues[j] < 10^5
//
// 【算法思路】
// 为避免深递归导致的栈溢出，改用从左到右逐元素推进的迭代动态规划，仅维护当前层的状态映射 f[(j, a)] = 最小代价。
// 初始状态为 (0, -1) -> 0（a = -1 表示当前段为空）。处理 nums[i] 时计算 na = a & nums[i]，若剩余元素不足或 na < andValues[j] 则剪枝丢弃。
// 合法状态可延续到下一层的 (j, na)；若 na == andValues[j] 则可在此截断并累加 nums[i] 到下一段 (j + 1, -1)（最后一段须在 i == n - 1 时结束）。
// 【图示推演】
// 示例：nums = [1, 4, 3, 3, 2], andValues = [0, 3, 3, 2]
// 初始：f = {(0, -1): 0}
// i=0(x=1): g = {(0, 1): 0}
// i=1(x=4): na=0==andValues[0] -> g = {(0, 0): 0, (1, -1): 4}
// 依次推进至 i=4，最终 f[(4, -1)] = 12。
// 【复杂度分析】
// 时间复杂度：O(n * m * log M)，每层活跃状态数为 O(m * log M)。
// 空间复杂度：O(m * log M)，仅保留当前层与下一层哈希表。
// ============================================================================
// clang-format on

class Solution {
public:
    int minimumValueSum(vector<int>& nums, vector<int>& andValues) {
        int n = nums.size(), m = andValues.size();
        const int stride = 100001;
        unordered_map<int, int> f;
        f[0] = 0;
        for (int i = 0; i < n; ++i) {
            unordered_map<int, int> g;
            for (auto& [key, cost] : f) {
                // 从压缩键解码已完成段数 j 与当前段按位与 a（-1 表示空段）
                int j = key / stride;
                int a = key % stride - 1;
                if (n - i < m - j) {
                    continue;
                }
                int na = a & nums[i];
                // 剪枝：按位与结果已小于目标值，后续不可能合法
                if (na < andValues[j]) {
                    continue;
                }
                // 转移一：将 nums[i] 留在当前第 j 段
                int nk = j * stride + na + 1;
                if (!g.contains(nk) || g[nk] > cost) {
                    g[nk] = cost;
                }
                // 转移二：按位与匹配目标，在下标 i 处截断并开启下一段
                if (na == andValues[j]) {
                    int t = cost + nums[i];
                    if (j + 1 == m) {
                        if (i == n - 1) {
                            int done = m * stride;
                            if (!g.contains(done) || g[done] > t) {
                                g[done] = t;
                            }
                        }
                    } else {
                        int nk2 = (j + 1) * stride;
                        if (!g.contains(nk2) || g[nk2] > t) {
                            g[nk2] = t;
                        }
                    }
                }
            }
            f.swap(g);
        }
        int done = m * stride;
        return f.contains(done) ? f[done] : -1;
    }
};
