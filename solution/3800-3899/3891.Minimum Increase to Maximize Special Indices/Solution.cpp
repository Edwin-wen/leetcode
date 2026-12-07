// clang-format off
// ============================================================================
// 3891. 最大化特殊下标数目的最少增加次数 - 方法一：记忆化搜索
// 【算法思路】
// 特殊下标（严格峰）不能相邻：当数组长度 n 为奇数时，最大峰数唯一对应选择所有奇数下标（允许跳过 0 次）；当 n 为偶数时，最大峰数对应在 [1, n-2] 中恰好跳过 1 个位置后隔一选一。
// 定义记忆化搜索 dfs(i, j) 表示从下标 i 开始、剩余 j 次跳过额度时的最小总增量：选择将 i 抬高为峰则花费 cost 并转移到 dfs(i + 2, j)；若 j > 0 还可跳过 i 转移到 dfs(i + 1, 0)，最终答案为 dfs(1, (n & 1) ^ 1)。
// 【图示推演】
// 以 nums = [2, 1, 1, 3]（n = 4 偶数，初始 j = 1）为例：
//   dfs(1, 1): 抬高下标 1 代价 max(0, max(2,1)+1-1)=2 -> 2 + dfs(3, 1) = 2
//              跳过下标 1 -> dfs(2, 0): 抬高下标 2 代价 max(0, max(1,3)+1-1)=3 -> 3 + dfs(4, 0) = 3
//   取较小值 min(2, 3) = 2
// 【复杂度分析】
// 时间复杂度：O(n)，状态总数 2n；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
private:
    vector<vector<long long>> f;
    vector<int> nums;
    int n;

public:
    long long minIncrease(vector<int>& nums) {
        this->nums = nums;
        n = nums.size();
        f.assign(n, vector<long long>(2, -1));
        // 奇数长度允许跳过 0 次，偶数长度允许跳过 1 次
        return dfs(1, (n & 1) ^ 1);
    }

    long long dfs(int i, int j) {
        if (i >= n - 1) {
            return 0;
        }
        if (f[i][j] != -1) {
            return f[i][j];
        }
        // 计算将 nums[i] 抬高至严格大于左右邻居所需的最小增量
        int cost = max(0, max(nums[i - 1], nums[i + 1]) + 1 - nums[i]);
        long long ans = cost + dfs(i + 2, j);
        if (j > 0) {
            // 若仍有跳过额度，尝试跳过当前下标并耗尽额度
            ans = min(ans, dfs(i + 1, 0));
        }
        return f[i][j] = ans;
    }
};
