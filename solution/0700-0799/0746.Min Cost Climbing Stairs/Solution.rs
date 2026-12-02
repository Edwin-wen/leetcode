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

impl Solution {
    pub fn min_cost_climbing_stairs(cost: Vec<i32>) -> i32 {
        let n = cost.len();
        let mut f = vec![-1; n];

        fn dfs(i: usize, cost: &Vec<i32>, f: &mut Vec<i32>, n: usize) -> i32 {
            // 超出台阶总长度即已登顶，返回 0
            if i >= n {
                return 0;
            }
            // 缓存未命中时递归求后续 1 阶与 2 阶的较小开销
            if f[i] < 0 {
                let next1 = dfs(i + 1, cost, f, n);
                let next2 = dfs(i + 2, cost, f, n);
                f[i] = cost[i] + next1.min(next2);
            }
            f[i]
        }

        // 从第 0 阶或第 1 阶开始攀爬取最小结果
        dfs(0, &cost, &mut f, n).min(dfs(1, &cost, &mut f, n))
    }
}
