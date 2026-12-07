// ============================================================================
// 97. 交错字符串 - 方法一：记忆化搜索
//
// 【题目描述】
// 给定三个字符串 s1、s2、s3，请你帮忙验证 s3 是否是由 s1 和 s2 交错 组成的。
//
// 两个字符串 s 和 t 交错 的定义与过程如下，其中每个字符串都会被分割成若干 非空 子字符串：
//
// - s = s_1 + s_2 + ... + s_n
//
// - t = t_1 + t_2 + ... + t_m
//
// - |n - m| <= 1
//
// - 交错 是 s_1 + t_1 + s_2 + t_2 + s_3 + t_3 + ... 或者 t_1 + s_1 + t_2 + s_2 + t_3 + s_3 + ...
//
// 注意：a + b 意味着字符串 a 和 b 连接。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：s1 = "aabcc", s2 = "dbbca", s3 = "aadbbcbcac"
// 输出：true
//
// 示例 2：
//
// 输入：s1 = "aabcc", s2 = "dbbca", s3 = "aadbbbaccc"
// 输出：false
//
// 示例 3：
//
// 输入：s1 = "", s2 = "", s3 = ""
// 输出：true
//
// 提示：
//
// - 0 <= s1.length, s2.length <= 100
//
// - 0 <= s3.length <= 200
//
// - s1、s2、和 s3 都由小写英文字母组成
//
// 进阶：您能否仅使用 O(s2.length) 额外的内存空间来解决它?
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

public class Solution {
    private int m;
    private int n;
    private string s1;
    private string s2;
    private string s3;
    private int[,] f;

    public bool IsInterleave(string s1, string s2, string s3) {
        m = s1.Length;
        n = s2.Length;
        // 总长度不等直接排除
        if (m + n != s3.Length) {
            return false;
        }
        this.s1 = s1;
        this.s2 = s2;
        this.s3 = s3;
        f = new int[m + 1, n + 1];
        return dfs(0, 0);
    }

    private bool dfs(int i, int j) {
        if (i >= m && j >= n) {
            return true;
        }
        // f[i, j] 非 0 表示已计算（1 为 true，-1 为 false），直接返回
        if (f[i, j] != 0) {
            return f[i, j] == 1;
        }
        f[i, j] = -1;
        // 尝试从 s1 消耗一个字符匹配 s3[i+j]
        if (i < m && s1[i] == s3[i + j] && dfs(i + 1, j)) {
            f[i, j] = 1;
        }
        // 若 s1 分支失败，尝试从 s2 消耗一个字符匹配 s3[i+j]
        if (f[i, j] == -1 && j < n && s2[j] == s3[i + j] && dfs(i, j + 1)) {
            f[i, j] = 1;
        }
        return f[i, j] == 1;
    }
}
