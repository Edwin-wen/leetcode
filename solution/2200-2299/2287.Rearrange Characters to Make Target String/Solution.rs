// ============================================================================
// 2287. 重排字符形成目标字符串 - 方法一：计数
//
// 【算法思路】
// 能拼出多少个 target 副本取决于瓶颈字符：分别统计 s 和 target 中 26 个小写字母的出现次数 cnt1 和 cnt2。
// 对于 target 中出现过的每个字符 c（cnt2[c] > 0），最多可支持 floor(cnt1[c] / cnt2[c]) 个副本，取所有这些比值的最小值即为答案。
//
// 【图示推演】
// 以 s = 「ilovecodingonleetcode」, target = 「code」 为例：
//   cnt2: c=1, o=1, d=1, e=1
//   cnt1: c=2, o=4, d=2, e=4
//   比值：min(2/1, 4/1, 2/1, 4/1) = min(2, 4, 2, 4) = 2 -> 返回 2。
//
// 【复杂度分析】
// 时间复杂度：O(n + m + |Sigma|)，其中 n、m 分别为 s 和 target 的长度，|Sigma| = 26。
// 空间复杂度：O(|Sigma|)，仅需两个长度为 26 的计数数组。
// ============================================================================

impl Solution {
    pub fn rearrange_characters(s: String, target: String) -> i32 {
        let mut count1 = [0; 26];
        let mut count2 = [0; 26];
        for c in s.as_bytes() {
            // 统计源字符串 s 中各字母的出现频次
            count1[(c - b'a') as usize] += 1;
        }
        for c in target.as_bytes() {
            // 统计目标字符串 target 中各字母的出现频次
            count2[(c - b'a') as usize] += 1;
        }
        let mut ans = i32::MAX;
        for i in 0..26 {
            if count2[i] != 0 {
                // 取所有需求字符供给比 count1[i] / count2[i] 的最小值
                ans = ans.min(count1[i] / count2[i]);
            }
        }
        ans
    }
}
