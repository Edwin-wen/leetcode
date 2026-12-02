// clang-format off
// ============================================================================
// 746. 使用最小花费爬楼梯 - 方法一：记忆化搜索
//
// 【算法思路】
// 定义 dfs(i) 表示从第 i 级台阶出发爬到楼梯顶部的最小总花费。
// 当 i >= n 时已越过楼顶，无需再支付费用，返回 0；否则在支付 cost[i] 后可选择走 1 步或 2 步，即 cost[i] + min(dfs(i + 1), dfs(i + 2))。
// 借助备忘录数组 f 缓存每个台阶的结果避免指数级重复递归，最终从 0 或 1 起步取 min(dfs(0), dfs(1))。
//
// 【图示推演】
// cost = [10, 15, 20], n = 3
// dfs(2) = 20 + min(dfs(3)=0, dfs(4)=0) = 20
// dfs(1) = 15 + min(dfs(2)=20, dfs(3)=0) = 15
// dfs(0) = 10 + min(dfs(1)=15, dfs(2)=20) = 25 -> min(dfs(0), dfs(1)) = 15
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为台阶数。
// ============================================================================
// clang-format on

class Solution {
public:
    int minCostClimbingStairs(vector<int>& cost) {
        int n = cost.size();
        int f[n];
        memset(f, -1, sizeof(f));
        auto dfs = [&](this auto&& dfs, int i) -> int {
            // 越过楼顶（i >= n）则无需继续付费，递归基准返回 0
            if (i >= n) {
                return 0;
            }
            // 未计算过时记忆化转移：支付 cost[i] 后走 1 步或 2 步
            if (f[i] < 0) {
                f[i] = cost[i] + min(dfs(i + 1), dfs(i + 2));
            }
            return f[i];
        };
        // 可从第 0 级或第 1 级起步，取两者最小花费
        return min(dfs(0), dfs(1));
    }
};
