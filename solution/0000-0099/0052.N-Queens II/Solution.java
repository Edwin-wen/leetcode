// clang-format off
// ============================================================================
// 52. N 皇后 II - 方法一：回溯
//
// 【题目描述】
// n 皇后问题 研究的是如何将 n 个皇后放置在 n × n 的棋盘上，并且使皇后彼此之间不能相互攻击。
//
// 给你一个整数 n ，返回 n 皇后问题 不同的解决方案的数量。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：n = 4
// 输出：2
// 解释：如上图所示，4 皇后问题存在两个不同的解法。
//
// 示例 2：
//
// 输入：n = 1
// 输出：1
//
// 提示：
//
// - 1 <= n <= 9
//
// 【算法思路】
// 本题仅要求统计不同方案的总数，无需构建和保存具体棋盘字符串。
// 沿用按行回溯策略：第 i 行枚举列 j，分别通过 cols[j]、dg[i + j]、udg[i - j + n] 在 O(1) 时间内检查同列与两条对角线是否冲突（+n 偏移保证下标非负）。
// 当搜索深度达到 i == n 时方案计数加一即可。
//
// 【图示推演】
// 以 n = 4 为例的回溯剪枝计数：
// i=0 尝试 j=0: i=1 无合法列 -> 剪枝回溯
// i=0 尝试 j=1: i=1 选 j=3 -> i=2 选 j=0 -> i=3 选 j=2 -> 到达 i=4, ans++ (1)
// i=0 尝试 j=2: 对称得到另一合法解 -> 到达 i=4, ans++ (2)
// i=0 尝试 j=3: i=1 无合法继续路径 -> 剪枝回溯 -> 最终返回 ans = 2
//
// 【复杂度分析】
// 时间复杂度 O(n!)：每行可选列数随深度递减且受对角线剪枝，最坏节点数不超过 n!。
// 空间复杂度 O(n)：递归深度与三个标记数组大小均为 O(n) 级别。
// ============================================================================
// clang-format on

class Solution {
    private int n;
    private int ans;
    private boolean[] cols = new boolean[10];
    private boolean[] dg = new boolean[20];
    private boolean[] udg = new boolean[20];

    public int totalNQueens(int n) {
        this.n = n;
        dfs(0);
        return ans;
    }

    private void dfs(int i) {
        // 到达第 n 行递归终点，累加一种有效摆法
        if (i == n) {
            ++ans;
            return;
        }
        for (int j = 0; j < n; ++j) {
            // 将两条斜线坐标映射为非负数组下标 a = i + j, b = i - j + n
            int a = i + j, b = i - j + n;
            if (cols[j] || dg[a] || udg[b]) {
                continue;
            }
            cols[j] = true;
            dg[a] = true;
            udg[b] = true;
            dfs(i + 1);
            // 回溯恢复列、正对角线与反对角线的可用状态
            cols[j] = false;
            dg[a] = false;
            udg[b] = false;
        }
    }
}