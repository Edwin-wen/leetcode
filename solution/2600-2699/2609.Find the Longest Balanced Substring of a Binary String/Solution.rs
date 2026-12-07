// ============================================================================
// 2609. 最长平衡子字符串 - 方法一：暴力枚举
// 【算法思路】
// 由于字符串长度 n <= 50，可以直接双重循环枚举所有子串 s[i..j]，并编写 check(i, j) 检验其是否平衡。
// 检验时从左到右扫描子串统计 '1' 的个数 cnt：一旦在出现 '1' 之后又遇到 '0' 则非法，
// 扫描结束后若 cnt * 2 == j - i + 1 说明 0 和 1 数量相等且所有 0 都在 1 之前，用子串长度更新答案。
// 【图示推演】
// s = 「01000111」：
//   check(0, 1) 「01」: cnt=1, 2*1==2 -> 合法，ans=2
//   check(2, 7) 「000111」: 先三个 0 后三个 1, cnt=3, 2*3==6 -> 合法，ans=6
//   check(0, 3) 「0100」: 遇 '1' 后又遇 '0' -> 立即返回 false
// 【复杂度分析】
// 时间复杂度：O(n^3)，枚举 O(n^2) 个子串，每次检查 O(n)。
// 空间复杂度：O(1)。
// ============================================================================

impl Solution {
    pub fn find_the_longest_balanced_substring(s: String) -> i32 {
        let check = |i: usize, j: usize| -> bool {
            let mut cnt = 0;

            for k in i..=j {
                if s.as_bytes()[k] == b'1' {
                    cnt += 1;
                // 出现 1 之后又遇到 0，直接返回 false
                } else if cnt > 0 {
                    return false;
                }
            }

            cnt * 2 == j - i + 1
        };

        let mut ans = 0;
        let n = s.len();
        for i in 0..n - 1 {
            // 倒序枚举右端点并结合当前最优解 ans 剪枝
            for j in (i + 1..n).rev() {
                if j - i + 1 < ans {
                    break;
                }

                if check(i, j) {
                    // 找到以 i 开头的最大平衡子串即可提前结束内层循环
                    ans = std::cmp::max(ans, j - i + 1);
                    break;
                }
            }
        }

        ans as i32
    }
}
