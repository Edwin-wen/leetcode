// ============================================================================
// 3499. 操作后最大活跃区段数 I - 方法一：贪心 + 双指针
// 【算法思路】
// 一次合法交易会选定一段被 「0」 包围的连续 「1」，先将其翻为 「0」（使左右两段 「0」 合并为一段更大的 「0」），再将合并后的整段 「0」 全部翻为 「1」。
// 因此，原有 「1」 的数量保持不变，本次交易带来的净收益恰好等于被该 「1」 段隔开的相邻两段连续 「0」 的长度之和。
// 用双指针按连续相同字符分组扫描：遇到 「1」 段直接累加其长度到 ans；遇到 「0」 段则用 pre + cur 更新最大收益 mx（pre 初始为负无穷以保证至少存在两段 「0」），最后返回 ans + mx。
// 【图示推演】
// 以 s = 「1000100」 为例：
//   分段扫描：
//     「1」   (len=1) -> ans = 1
//     「000」 (len=3) -> pre=-inf, mx=0 -> 更新 pre=3
//     「1」   (len=1) -> ans = 2
//     「00」  (len=2) -> mx = max(0, 3+2) = 5 -> 更新 pre=2
//   最终最大活跃区段数 = ans + mx = 2 + 5 = 7。
// 【复杂度分析】
// 时间复杂度：O(n)，双指针单次线性扫描字符串。
// 空间复杂度：O(1)。
// ============================================================================

impl Solution {
    pub fn max_active_sections_after_trade(s: String) -> i32 {
        // 利用 chunk_by 按连续相同字节分段并折叠统计 1 的总数与最大相邻 0 段和
        let (ones_count, _, max_gain) = s.as_bytes().chunk_by(|left, right| left == right).fold(
            (0, i32::MIN, 0),
            |(ones_count, previous_zeros, max_gain), block| {
                let block_length = block.len() as i32;
                if block[0] == b'1' {
                    // 遇到 「1」 段时累加活跃区段数
                    (ones_count + block_length, previous_zeros, max_gain)
                } else {
                    (
                        ones_count,
                        block_length,
                        // 遇到 「0」 段时用前一段 0 长度与当前段长度之和更新最大净收益
                        max_gain.max(previous_zeros + block_length),
                    )
                }
            },
        );
        ones_count + max_gain
    }
}
