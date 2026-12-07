// clang-format off
// ============================================================================
// 3117. 划分数组得到最小的值之和 - 方法一：记忆化搜索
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
