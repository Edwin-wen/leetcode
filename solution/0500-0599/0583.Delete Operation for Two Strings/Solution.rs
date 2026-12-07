// ============================================================================
// 583. 两个字符串的删除操作 - 方法一：动态规划
//
// 【题目描述】
// 给定两个单词 word1 和 word2 ，返回使得 word1 和 word2 相同所需的最小步数。
//
// 每步 可以删除任意一个字符串中的一个字符。
//
// 示例 1：
//
// 输入: word1 = "sea", word2 = "eat"
// 输出: 2
// 解释: 第一步将 "sea" 变为 "ea" ，第二步将 "eat "变为 "ea"
//
// 示例 2:
//
// 输入：word1 = "leetcode", word2 = "etco"
// 输出：4
//
// 提示：
//
// - 1 <= word1.length, word2.length <= 500
//
// - word1 和 word2 只包含小写英文字母
//
// 【算法思路】
// 设 f[i][j] 表示使 word1 前 i 个字符与 word2 前 j 个字符相同所需的最少删除步数。
// 边界为空串与长度为 k 的前缀匹配需删 k 次；若 word1[i-1] == word2[j-1] 则无需删除直接继承 f[i-1][j-1]，
// 否则从删去 word1[i-1] 或删去 word2[j-1] 两种决策中取最小值加 1。
//
// 【图示推演】
//   word1 = 「sea」, word2 = 「eat」
//       ''  e  a  t
//   ''   0  1  2  3
//   s    1  2  3  4
//   e    2 [1] 2  3   (e==e -> f[1][1]=0+1? f[2][1]=f[1][0]=1)
//   a    3  2 [1][2]  (a==a -> f[3][2]=1, 最后 f[3][3]=min(2,1)+1=2)
//
// 【复杂度分析】
// 时间复杂度 O(mn)，空间复杂度 O(mn)，其中 m、n 分别为 word1 和 word2 的长度。
//
// 【语言实现说明】
// 先将两字符串转为 Vec<char> 以支持 O(1) 按下标读取字符。
// ============================================================================

impl Solution {
    pub fn min_distance(word1: String, word2: String) -> i32 {
        let m = word1.len();
        let n = word2.len();
        let s: Vec<char> = word1.chars().collect();
        let t: Vec<char> = word2.chars().collect();
        let mut f = vec![vec![0; n + 1]; m + 1];

        // 设置任一前缀为空时的基准删除次数
        for i in 0..=m {
            f[i][0] = i as i32;
        }
        for j in 0..=n {
            f[0][j] = j as i32;
        }

        for i in 1..=m {
            for j in 1..=n {
                let a = s[i - 1];
                let b = t[j - 1];
                // 两字符相等时无需额外删除
                if a == b {
                    f[i][j] = f[i - 1][j - 1];
                } else {
                    // 两字符不等时从删除左侧或右侧字符的子问题转移
                    f[i][j] = std::cmp::min(f[i - 1][j], f[i][j - 1]) + 1;
                }
            }
        }
        f[m][n]
    }
}
