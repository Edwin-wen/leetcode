// ============================================================================
// 2042. 检查句子中的数字是否递增 - 方法一：模拟
// 【算法思路】
// 句子中的 token 由单个空格分隔，且每个 token 要么是纯数字正整数，要么是纯小写字母单词。
// 按空格切分句子并遍历每个 token，维护上一个出现的数字 pre；若当前 token 首字符为数字，则解析为整数 cur，若 cur <= pre 则立即返回 false，否则更新 pre = cur。
// 【图示推演】
// 示例：s = 「1 box has 3 blue 4 red 6」
//   token=「1」 -> cur=1 > pre=0，更新 pre=1
//   token=「box」「has」 -> 字母单词，跳过
//   token=「3」 -> cur=3 > pre=1，更新 pre=3
//   token=「4」 -> cur=4 > pre=3，更新 pre=4
//   token=「6」 -> cur=6 > pre=4，遍历结束返回 true
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为字符串 s 的长度。
// 空间复杂度：O(n)，切分字符串产生临时存储（单遍字符扫描实现可优化至 O(1)）。
// ============================================================================

impl Solution {
    pub fn are_numbers_ascending(s: String) -> bool {
        let mut pre = -1;
        for cur in s.split(' ') {
            // 判断首字节是否为数字字符
            if cur.as_bytes()[0] <= b'9' {
                let num = cur.parse::<i32>().unwrap();
                // 比较当前数值与上一个数值 pre，不严格递增则返回 false
                if num <= pre {
                    return false;
                }
                pre = num;
            }
        }
        true
    }
}
