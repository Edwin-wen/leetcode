// clang-format off
// ============================================================================
// 1092. 最短公共超序列 - 方法一：动态规划 + 构造
//
// 【算法思路】
// 最短公共超序列的长度等于 |str1| + |str2| - LCS(str1, str2)，其中公共子序列只需保留一次，其余字符按相对顺序插入。
// 先用二维动态规划求出两串前缀的最长公共子序列长度表 f[i][j]，再从右下角 (m, n) 逆向回溯转移路径，收集字符后反转即可。
//
// 【图示推演】
// str1 = 「abac」(m=4), str2 = 「cab」(n=3), LCS = 「ab」(长度 2)
// 从 (i=4, j=3) 回溯：
//   (4,3) f[4][3]=2 == f[3][3] -> 取 str1[3]='c', i->3
//   (3,3) f[3][3]=2 == f[2][3] -> 取 str1[2]='a', i->2
//   (2,3) f[2][3]=2 != f[1][3], f[2][2] -> str1[1]==str2[2]='b', 取 'b', i->1, j->2
//   (1,2) str1[0]==str2[1]='a', 取 'a', i->0, j->1
//   (0,1) i==0 -> 取 str2[0]='c', j->0
// 逆序收集 「cabac」 反转后得 「cabac」
//
// 【复杂度分析】
// 时间复杂度 O(mn)，空间复杂度 O(mn)，其中 m、n 分别为两字符串长度。
// ============================================================================
// clang-format on

class Solution {
public:
    string shortestCommonSupersequence(string str1, string str2) {
        int m = str1.size(), n = str2.size();
        vector<vector<int>> f(m + 1, vector<int>(n + 1));
        for (int i = 1; i <= m; ++i) {
            // 构建最长公共子序列长度表 f[i][j]
            for (int j = 1; j <= n; ++j) {
                if (str1[i - 1] == str2[j - 1])
                    f[i][j] = f[i - 1][j - 1] + 1;
                else
                    f[i][j] = max(f[i - 1][j], f[i][j - 1]);
            }
        }
        int i = m, j = n;
        string ans;
        // 从 (m, n) 沿 DP 状态转移路径逆向回溯构造超序列
        while (i || j) {
            if (i == 0)
                ans += str2[--j];
            else if (j == 0)
                ans += str1[--i];
            else {
                // 若状态来自上方或左方，仅输出对应串多出的单个字符；否则输出公共字符并同时前移
                if (f[i][j] == f[i - 1][j])
                    ans += str1[--i];
                else if (f[i][j] == f[i][j - 1])
                    ans += str2[--j];
                else
                    ans += str1[--i], --j;
            }
        }
        reverse(ans.begin(), ans.end());
        return ans;
    }
};