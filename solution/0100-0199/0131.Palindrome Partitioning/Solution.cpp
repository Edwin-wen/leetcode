// clang-format off
// ============================================================================
// 131. 分割回文串 - 方法一：预处理 + DFS(回溯)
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
// clang-format on

class Solution {
public:
    vector<vector<string>> partition(string s) {
        int n = s.size();
        bool f[n][n];
        memset(f, true, sizeof(f));
        // 倒序枚举左端点 i、正序枚举右端点 j，保证 f[i+1][j-1] 已先算出
        for (int i = n - 1; i >= 0; --i) {
            for (int j = i + 1; j < n; ++j) {
                f[i][j] = s[i] == s[j] && f[i + 1][j - 1];
            }
        }
        vector<vector<string>> ans;
        vector<string> t;
        auto dfs = [&](this auto&& dfs, int i) -> void {
            // 到达字符串末尾说明完成一组全回文分割，保存快照
            if (i == n) {
                ans.emplace_back(t);
                return;
            }
            for (int j = i; j < n; ++j) {
                // O(1) 查询 s[i..j] 是否回文，合法则切分并继续递归剩余后缀
                if (f[i][j]) {
                    t.emplace_back(s.substr(i, j - i + 1));
                    dfs(j + 1);
                    t.pop_back();
                }
            }
        };
        dfs(0);
        return ans;
    }
};
