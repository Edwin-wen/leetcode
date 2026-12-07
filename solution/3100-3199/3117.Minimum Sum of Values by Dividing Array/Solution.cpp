// clang-format off
// ============================================================================
// 3117. 划分数组得到最小的值之和 - 方法一：记忆化搜索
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
// 定义 dfs(i, j, a) 表示从下标 i 开始、已完成 j 段划分且当前段已有元素的累积按位与为 a（空段为 -1）时的最小子数组值之和。
// 按位与具有单调不增性：将 a 与 nums[i] 相与后，若 a < andValues[j] 则后续不可能再等于目标，直接剪枝返回 inf；若剩余元素不足 m - j 个同样返回 inf。
// 否则可选择将 nums[i] 留在当前段 dfs(i + 1, j, a)；若恰有 a == andValues[j]，还可在此截断并计入末尾值 nums[i]，转移至 dfs(i + 1, j + 1, -1) + nums[i]。用哈希表记忆化状态 (i, j, a)。
// 【图示推演】
// 示例：nums = [1, 4, 3, 3, 2], andValues = [0, 3, 3, 2]
// dfs(0,0,-1): a=1 > 0 只能延续 -> dfs(1,0,1): a=1&4=0 == andValues[0]，截断 +4
// dfs(2,1,-1): a=3 == andValues[1]，截断 +3 -> dfs(3,2,-1): a=3 == andValues[2]，截断 +3
// dfs(4,3,-1): a=2 == andValues[3]，截断 +2 -> dfs(5,4,-1) 返回 0，总和 4+3+3+2 = 12。
// 【复杂度分析】
// 时间复杂度：O(n * m * log M)，其中 n、m 分别为两数组长度，M 为 nums 最大值（固定右端点时不同按位与值至多 O(log M) 种）。
// 空间复杂度：O(n * m * log M)，用于记忆化哈希表与递归栈。
// ============================================================================
// clang-format on

class Solution {
public:
    int minimumValueSum(vector<int>& nums, vector<int>& andValues) {
        this->nums = nums;
        this->andValues = andValues;
        n = nums.size();
        m = andValues.size();
        int ans = dfs(0, 0, -1);
        return ans >= inf ? -1 : ans;
    }

private:
    vector<int> nums;
    vector<int> andValues;
    int n;
    int m;
    const int inf = 1 << 29;
    unordered_map<long long, int> f;

    int dfs(int i, int j, int a) {
        // 剪枝：剩余元素不足以划分出剩余的 m - j 个子数组
        if (n - i < m - j) {
            return inf;
        }
        if (j == m) {
            return i == n ? 0 : inf;
        }
        a &= nums[i];
        // 剪枝：按位与只会单调减小，小于目标值则不可能合法
        if (a < andValues[j]) {
            return inf;
        }
        // 将三维状态 (i, j, a) 压缩为 64 位整数作为哈希键
        long long key = (long long) i << 36 | (long long) j << 32 | a;
        if (f.contains(key)) {
            return f[key];
        }
        int ans = dfs(i + 1, j, a);
        if (a == andValues[j]) {
            // 当前段按位与恰好等于目标值，尝试在此处截断并计入 nums[i]
            ans = min(ans, dfs(i + 1, j + 1, -1) + nums[i]);
        }
        return f[key] = ans;
    }
};
