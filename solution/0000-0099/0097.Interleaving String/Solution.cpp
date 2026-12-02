// clang-format off
// ============================================================================
// 97. 交错字符串 - 方法一：记忆化搜索
//
// 【算法思路】
// 先校验长度条件 m + n == |s3|，不等直接返回 false。定义 dfs(i, j) 表示 s1[i..] 与 s2[j..] 能否交错拼出 s3[i+j..]，因为已消耗字符总数固定决定了当前在 s3 中的匹配下标 k = i + j。
// 若 i >= m 且 j >= n 说明全部匹配完毕返回 true；否则若 s1[i] == s3[k] 可尝试匹配 s1 并递归 dfs(i+1, j)，若失败且 s2[j] == s3[k] 再尝试匹配 s2 并递归 dfs(i, j+1)。使用二维数组或哈希表缓存 (i, j) 结果防止重复搜索。
//
// 【图示推演】
// 示例：s1 = 「aabcc」, s2 = 「dbbca」, s3 = 「aadbbcbcac」
// dfs(0,0) -> s1[0]=「a」==s3[0]: 进入 dfs(1,0)
// dfs(1,0) -> s1[1]=「a」==s3[1]: 进入 dfs(2,0)
// dfs(2,0) -> s1[2]=「b」!=s3[2]=「d」, s2[0]=「d」==s3[2]: 进入 dfs(2,1)
// ... 沿 s1 与 s2 交替推进至 dfs(5,5) 越界返回 true
//
// 【复杂度分析】
// 时间复杂度：O(mn)，共有 (m+1)*(n+1) 个状态，每个状态至多计算一次；空间复杂度：O(mn)。
// ============================================================================
// clang-format on

class Solution {
public:
    bool isInterleave(string s1, string s2, string s3) {
        int m = s1.size(), n = s2.size();
        // 长度之和不等于 s3 长度时不可能交错组成，直接剪枝
        if (m + n != s3.size()) {
            return false;
        }
        vector<vector<int>> f(m + 1, vector<int>(n + 1, -1));
        function<bool(int, int)> dfs = [&](int i, int j) {
            // s1 与 s2 均已耗尽，说明前缀全部匹配成功
            if (i >= m && j >= n) {
                return true;
            }
            if (f[i][j] != -1) {
                return f[i][j] == 1;
            }
            f[i][j] = 0;
            int k = i + j;
            // 优先尝试用 s1[i] 匹配 s3[i+j]，成功后记忆化为 1
            if (i < m && s1[i] == s3[k] && dfs(i + 1, j)) {
                f[i][j] = 1;
            }
            // 若前支未成功，再尝试用 s2[j] 匹配 s3[i+j]
            if (!f[i][j] && j < n && s2[j] == s3[k] && dfs(i, j + 1)) {
                f[i][j] = 1;
            }
            return f[i][j] == 1;
        };
        return dfs(0, 0);
    }
};