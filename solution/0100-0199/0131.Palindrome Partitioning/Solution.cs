// ============================================================================
// 131. 分割回文串 - 方法一：预处理 + DFS(回溯)
//
// 【题目描述】
// 给你一个字符串 s，请你将 s 分割成一些 子串，使每个子串都是 回文串 。返回 s 所有可能的分割方案。
//
// 示例 1：
//
// 输入：s = "aab"
// 输出：[["a","a","b"],["aa","b"]]
//
// 示例 2：
//
// 输入：s = "a"
// 输出：[["a"]]
//
// 提示：
//
// - 1 <= s.length <= 16
//
// - s 仅由小写英文字母组成
//
// 【算法思路】
// 为了避免在回溯枚举切割方案时反复双指针检查子串是否回文，先用区间动态规划预处理布尔数组 f[i][j]，表示子串 s[i..j] 是否为回文串。
// 状态转移方程为 f[i][j] = (s[i] == s[j]) && f[i+1][j-1]（长度 <= 2 时由初始化全部为 true 覆盖），因此 i 需从大到小倒序枚举、j 从 i+1 向右枚举。
// 随后定义 dfs(i) 表示从下标 i 开始切割后缀 s[i..n-1]：若 i == n 说明完成一种合法划分，拷贝当前路径 t 加入结果；否则枚举所有满足 f[i][j] 为真的切分终点 j，将 s[i..j] 压入 t 后递归 dfs(j+1) 并回溯弹出。
//
// 【图示推演】
// 示例：s = 「aab」
// 预处理 f: f[0][0]=T, f[0][1]=T('aa'), f[1][1]=T, f[2][2]=T, 其余为 F
// dfs(0) --切「a」(f[0][0])--> dfs(1) --切「a」--> dfs(2) --切「b」--> dfs(3) 收集 [a,a,b]
//        --切「aa」(f[0][1])--> dfs(2) --切「b」--> dfs(3) 收集 [aa,b]
//
// 【复杂度分析】
// - 时间复杂度：O(n * 2^n)，长度为 n 的字符串至多有 2^(n-1) 种切割方式，每种方案拷贝耗时 O(n)；预处理 DP 耗时 O(n^2)。
// - 空间复杂度：O(n^2)，用于存放回文判定 DP 表 f 及深度不超过 n 的递归栈。
// ============================================================================

public class Solution {
    private int n;
    private string s;
    private bool[,] f;
    private IList<IList<string>> ans = new List<IList<string>>();
    private IList<string> t = new List<string>();

    public IList<IList<string>> Partition(string s) {
        n = s.Length;
        this.s = s;
        f = new bool[n, n];
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j <= i; ++j) {
                f[i, j] = true;
            }
        }
        // 区间 DP 预处理回文矩阵 f[i, j]，依赖左下方 f[i+1, j-1] 故 i 倒序
        for (int i = n - 1; i >= 0; --i) {
            for (int j = i + 1; j < n; ++j) {
                f[i, j] = s[i] == s[j] && f[i + 1, j - 1];
            }
        }
        dfs(0);
        return ans;
    }

    private void dfs(int i) {
        // 所有字符均已划分完毕，将当前分割方案复制进答案
        if (i == n) {
            ans.Add(new List<string>(t));
            return;
        }
        for (int j = i; j < n; ++j) {
            // 枚举下一个回文前缀 s[i..j]，加入路径并向 j+1 回溯搜索
            if (f[i, j]) {
                t.Add(s.Substring(i, j + 1 - i));
                dfs(j + 1);
                t.RemoveAt(t.Count - 1);
            }
        }
    }
}
