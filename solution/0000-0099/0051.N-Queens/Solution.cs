// ============================================================================
// 51. N 皇后 - 方法一：DFS(回溯)
//
// 【算法思路】
// 每行恰好放置一个皇后，因此只需按行 i 从 0 到 n - 1 递归枚举列号 j，便天然消除了同行冲突。
// 同一列 j、同一正对角线（i + j 为定值）和同一反对角线（n - i + j 为定值）各自通过布尔/整型数组在 O(1) 时间内判重与标记。
// 仅当三项标记均为空闲时在棋盘 (i, j) 落子 'Q' 并进入第 i + 1 行；回溯时复原棋盘为 '.' 并撤销三项占用标记。
//
// 【图示推演】
// 以 n = 4 为例，棋盘坐标的斜线映射规律：
// i + j（正对角线编号）   n - i + j（反对角线编号）
//   0  1  2  3              4  5  6  7
//   1  2  3  4              3  4  5  6
//   2  3  4  5              2  3  4  5
// 按行搜索找到一组合法放置如 [.Q.., ...Q, Q..., ..Q.] 时收纳入解集。
//
// 【复杂度分析】
// 时间复杂度 O(n! * n^2)：回溯搜索空间不超过 n! 个节点，每个合法解拷贝 n x n 棋盘需 O(n^2)。
// 空间复杂度 O(n)：列与两条对角线标记数组及递归栈深度均为 O(n)（不含返回值）。
// ============================================================================

public class Solution {
    private int n;
    private int[] col;
    private int[] dg;
    private int[] udg;
    private IList<IList<string>> ans = new List<IList<string>>();
    private IList<string> t = new List<string>();

    public IList<IList<string>> SolveNQueens(int n) {
        this.n = n;
        col = new int[n];
        dg = new int[n << 1];
        udg = new int[n << 1];
        dfs(0);
        return ans;
    }

    private void dfs(int i) {
        if (i == n) {
            // 前 n 行均合法放置完毕，复制当前棋盘行列表作为一组解
            ans.Add(new List<string>(t));
            return;
        }
        for (int j = 0; j < n; ++j) {
            // 同一列、同一正对角线 (i + j) 与同一反对角线 (n - i + j) 均空闲才可落子
            if (col[j] + dg[i + j] + udg[n - i + j] == 0) {
                char[] row = new char[n];
                Array.Fill(row, '.');
                row[j] = 'Q';
                t.Add(new string(row));
                col[j] = dg[i + j] = udg[n - i + j] = 1;
                dfs(i + 1);
                // 回溯恢复列与两条对角线占用标记，并弹出本行构造的字符串
                col[j] = dg[i + j] = udg[n - i + j] = 0;
                t.RemoveAt(t.Count - 1);
            }
        }
    }
}
