// clang-format off
// ============================================================================
// 879. 盈利计划 - 方法一：记忆化搜索
//
// 【题目描述】
// 集团里有 n 名员工，他们可以完成各种各样的工作创造利润。
//
// 第 i 种工作会产生 profit[i] 的利润，它要求 group[i] 名成员共同参与。如果成员参与了其中一项工作，就不能参与另一项工作。
//
// 工作的任何至少产生 minProfit 利润的子集称为 盈利计划 。并且工作的成员总数最多为 n 。
//
// 有多少种计划可以选择？因为答案很大，所以 返回结果模 10^9 + 7 的值。
//
// 示例 1：
//
// 输入：n = 5, minProfit = 3, group = [2,2], profit = [2,3]
// 输出：2
// 解释：至少产生 3 的利润，该集团可以完成工作 0 和工作 1 ，或仅完成工作 1 。
// 总的来说，有两种计划。
//
// 示例 2：
//
// 输入：n = 10, minProfit = 5, group = [2,3,5], profit = [6,7,8]
// 输出：7
// 解释：至少产生 5 的利润，只要完成其中一种工作就行，所以该集团可以完成任何工作。
// 有 7 种可能的计划：(0)，(1)，(2)，(0,1)，(0,2)，(1,2)，以及 (0,1,2) 。
//
// 提示：
//
// - 1
//
// - 0
//
// - 1
//
// - 1
//
// - profit.length == group.length
//
// - 0
//
// 【算法思路】
// 将问题建模为二维费用的 0-1 背包计数：定义 dfs(i, j, k) 表示考虑第 i..m-1 个工作、当前已用 j 名员工、已获利润为 k（超过 minProfit 的部分统一封顶为 minProfit）时的盈利计划方案数。
// 利润封顶到 minProfit 是关键剪枝：一旦利润达到或超过 minProfit，后续是否继续增加利润都不影响「至少产生 minProfit」的判定，从而把利润维压缩到 [0, minProfit]。
// 对于第 i 个工作，可选择不选 dfs(i+1, j, k)，若人数足够（j + group[i] <= n）还可选择做该工作 dfs(i+1, j + group[i], min(k + profit[i], minProfit))，两者相加取模并缓存。
//
// 【图示推演】
// 示例：n = 5, minProfit = 3, group = [2, 2], profit = [2, 3]
// dfs(0, 0, 0):
//   不选工作0 -> dfs(1, 0, 0):
//     不选工作1 -> dfs(2, 0, 0) = 0
//     选工作1   -> dfs(2, 2, min(3,3)=3) = 1
//   选工作0   -> dfs(1, 2, 2):
//     不选工作1 -> dfs(2, 2, 2) = 0
//     选工作1   -> dfs(2, 4, min(5,3)=3) = 1
// 总方案数 = 1 + 1 = 2
//
// 【复杂度分析】
// - 时间复杂度：O(m * n * minProfit)，其中 m 为工作数量，状态总数为 m * (n + 1) * (minProfit + 1)。
// - 空间复杂度：O(m * n * minProfit)，用于存储三维记忆化数组。
// ============================================================================
// clang-format on

class Solution {
    private Integer[][][] f;
    private int m;
    private int n;
    private int minProfit;
    private int[] group;
    private int[] profit;
    private final int mod = (int) 1e9 + 7;

    public int profitableSchemes(int n, int minProfit, int[] group, int[] profit) {
        m = group.length;
        this.n = n;
        f = new Integer[m][n + 1][minProfit + 1];
        this.minProfit = minProfit;
        this.group = group;
        this.profit = profit;
        return dfs(0, 0, 0);
    }

    private int dfs(int i, int j, int k) {
        // 所有工作处理完，检查利润是否达到 minProfit
        if (i >= m) {
            return k == minProfit ? 1 : 0;
        }
        if (f[i][j][k] != null) {
            return f[i][j][k];
        }
        // 不选第 i 个工作的方案数
        int ans = dfs(i + 1, j, k);
        if (j + group[i] <= n) {
            // 人数允许时选第 i 个工作，利润上限截断为 minProfit
            ans += dfs(i + 1, j + group[i], Math.min(k + profit[i], minProfit));
        }
        ans %= mod;
        return f[i][j][k] = ans;
    }
}