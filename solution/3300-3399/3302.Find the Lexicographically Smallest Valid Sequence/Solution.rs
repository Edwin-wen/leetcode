// ============================================================================
// 3302. 字典序最小的合法序列 - 方法一：贪心 + 双指针
// 【题目描述】
// 给你两个字符串 word1 和 word2 。
//
// 如果一个字符串 x 修改 至多 一个字符会变成 y ，那么我们称它与 y 几乎相等 。
//
// 如果一个下标序列 seq 满足以下条件，我们称它是 合法的 ：
//
// - 下标序列是 升序 的。
//
// - 将 word1 中这些下标对应的字符 按顺序 连接，得到一个与 word2 几乎相等 的字符串。
//
// 请你返回一个长度为 word2.length 的数组，表示一个 字典序最小 的 合法 下标序列。如果不存在这样的序列，请你返回一个 空 数组。
//
// 注意 ，答案数组必须是字典序最小的下标数组，而 不是 由这些下标连接形成的字符串。
//
// 示例 1：
//
// 输入：word1 = "vbcca", word2 = "abc"
//
// 输出：[0,1,2]
//
// 解释：
//
// 字典序最小的合法下标序列为 [0, 1, 2] ：
//
// - 将 word1[0] 变为 'a' 。
//
// - word1[1] 已经是 'b' 。
//
// - word1[2] 已经是 'c' 。
//
// 示例 2：
//
// 输入：word1 = "bacdc", word2 = "abc"
//
// 输出：[1,2,4]
//
// 解释：
//
// 字典序最小的合法下标序列为 [1, 2, 4] ：
//
// - word1[1] 已经是 'a' 。
//
// - 将 word1[2] 变为 'b' 。
//
// - word1[4] 已经是 'c' 。
//
// 示例 3：
//
// 输入：word1 = "aaaaaa", word2 = "aaabc"
//
// 输出：[]
//
// 解释：
//
// 没有合法的下标序列。
//
// 示例 4：
//
// 输入：word1 = "abc", word2 = "ab"
//
// 输出：[0,1]
//
// 提示：
//
// - 1 <= word2.length < word1.length <= 3 * 10^5
//
// - word1 和 word2 只包含小写英文字母。
//
// 【算法思路】
// 要使选出的下标序列字典序最小，应从左到右尽可能早地选出下标。关键在于当前字符失配时，能否消耗唯一的修改机会。
// 先从右向左双指针预处理后缀数组 suf[i]，表示 word1[i..] 最多能匹配到的 word2 后缀起始下标（即 word2[suf[i]..] 是 word1[i..] 的子序列）。再从左向右扫描 word1：若 word1[i] == word2[j] 则直接选中；否则若尚未修改且 suf[i+1] <= j+1，说明修改当前位后剩余后缀仍能完全匹配，立即消耗修改机会并选中 i。
// 【图示推演】
// word1 = 「bacdc」, word2 = 「abc」 (m=5, n=3)
// 从右往左求 suf: suf[5]=3, suf[4]=2('c'), suf[3]=2, suf[2]=2, suf[1]=2, suf[0]=2
// 从左往右贪心: i=0('b'!=a): suf[1]=2 > 1 不能改; i=1('a'==a): 选 1, j=1
//   i=2('c'!=b): 未改且 suf[3]=2 <= 2 -> 改并选 2, changed=true, j=2
//   i=4('c'==c): 选 4, j=3 == n -> 返回 [1, 2, 4]
// 【复杂度分析】
// 时间复杂度：O(m + n)，其中 m = len(word1)，n = len(word2)，正反各遍历一次。
// 空间复杂度：O(m)（或 O(n)），用于存储后缀匹配信息。
//
// 【语言实现说明】
// Rust 实现直接用长度为 word2.len() 的 positions 数组倒序记录 word2 每个字符在 word1 中最靠右的匹配下标，正序扫描时通过 index < positions[matched_count + 1] 判断消耗修改机会后剩余后缀是否仍可匹配，空间复杂度优化为 O(n)。
// ============================================================================

impl Solution {
    pub fn valid_sequence(word1: String, word2: String) -> Vec<i32> {
        let word1_bytes = word1.as_bytes();
        let word2_bytes = word2.as_bytes();
        let mut positions = vec![-1i32; word2_bytes.len()];
        let mut word2_index = word2_bytes.len() as isize - 1;
        let mut word1_index = word1_bytes.len() as isize - 1;
        // 从右向左匹配，记录 word2 每个字符在 word1 中最靠右的匹配位置
        while word1_index >= 0 && word2_index >= 0 {
            if word1_bytes[word1_index as usize] == word2_bytes[word2_index as usize] {
                positions[word2_index as usize] = word1_index as i32;
                word2_index -= 1;
            }
            word1_index -= 1;
        }
        let mut mismatch_available = true;
        let mut matched_count = 0usize;
        for (index, &byte) in word1_bytes.iter().enumerate() {
            if matched_count == word2_bytes.len() {
                break;
            }
            // 字符直接匹配，贪心记录当前最靠左的下标
            if byte == word2_bytes[matched_count] {
                positions[matched_count] = index as i32;
                matched_count += 1;
            // 尚未修改且后续字符最右匹配位置在当前下标右侧时，消耗修改机会选中 index
            } else if mismatch_available
                && (matched_count + 1 == word2_bytes.len()
                    || (index as i32) < positions[matched_count + 1])
            {
                mismatch_available = false;
                positions[matched_count] = index as i32;
                matched_count += 1;
            }
        }
        if matched_count == word2_bytes.len() {
            positions
        } else {
            Vec::new()
        }
    }
}
