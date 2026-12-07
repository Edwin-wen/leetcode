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

impl Solution {
    #[allow(dead_code)]
    pub fn is_interleave(s1: String, s2: String, s3: String) -> bool {
        let n = s1.len();
        let m = s2.len();

        // 长度之和不等于 s3 长度直接返回 false
        if s1.len() + s2.len() != s3.len() {
            return false;
        }

        let mut record = vec![vec![-1; m + 1]; n + 1];

        Self::dfs(
            &mut record,
            n,
            m,
            0,
            0,
            &s1.chars().collect(),
            &s2.chars().collect(),
            &s3.chars().collect(),
        )
    }

    #[allow(dead_code)]
    fn dfs(
        record: &mut Vec<Vec<i32>>,
        n: usize,
        m: usize,
        i: usize,
        j: usize,
        s1: &Vec<char>,
        s2: &Vec<char>,
        s3: &Vec<char>,
    ) -> bool {
        if i >= n && j >= m {
            return true;
        }

        // 读取已缓存的状态结果，避免重复计算
        if record[i][j] != -1 {
            return record[i][j] == 1;
        }

        // Set the initial value
        record[i][j] = 0;
        let k = i + j;

        // Let's try `s1` first
        // 若 s1[i] 匹配 s3[k] 则先走 s1 分支
        if i < n && s1[i] == s3[k] && Self::dfs(record, n, m, i + 1, j, s1, s2, s3) {
            record[i][j] = 1;
        }

        // If the first approach does not succeed, let's then try `s2`
        // 若 s1 分支未成功再尝试匹配 s2[j]
        if record[i][j] == 0
            && j < m
            && s2[j] == s3[k]
            && Self::dfs(record, n, m, i, j + 1, s1, s2, s3)
        {
            record[i][j] = 1;
        }

        record[i][j] == 1
    }
}
