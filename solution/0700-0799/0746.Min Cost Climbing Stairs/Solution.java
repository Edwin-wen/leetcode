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
    private Integer[] f;
    private int[] cost;

    public int minCostClimbingStairs(int[] cost) {
        this.cost = cost;
        f = new Integer[cost.length];
        // 从第 0 或第 1 级出发择优
        return Math.min(dfs(0), dfs(1));
    }

    private int dfs(int i) {
        // 抵达楼顶及以上位置时递归边界返回 0
        if (i >= cost.length) {
            return 0;
        }
        // 利用包装数组判 null 实现记忆化缓存，避免重复递归
        if (f[i] == null) {
            f[i] = cost[i] + Math.min(dfs(i + 1), dfs(i + 2));
        }
        return f[i];
    }
}
