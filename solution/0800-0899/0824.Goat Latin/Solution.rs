// ============================================================================
// 824. 山羊拉丁文 - 方法一：模拟
// 【算法思路】
// 按空格将句子 sentence 切分为单词列表，从 1 开始对每个单词下标 i 逐一按规则改写：
// 1）判断首字母（忽略大小写）是否为元音 a、e、i、o、u：若是元音则保持原单词顺序；若是辅音则将首字母移到单词末尾。
// 2）在末尾统一追加后缀「ma」，再根据当前单词从 1 起的索引追加 i 个字母「a」。
// 最后用单个空格将处理后的所有单词重新拼接成字符串返回。
// 【图示推演】
// 输入：sentence = 「I speak Goat Latin」
//   第1词「I」   (元音) -> 「I」 + 「ma」 + 「a」     = 「Imaa」
//   第2词「speak」(辅音) -> 「peaks」 + 「ma」 + 「aa」 = 「peaksmaaa」
//   第3词「Goat」 (辅音) -> 「oatG」 + 「ma」 + 「aaa」 = 「oatGmaaaa」
//   第4词「Latin」(辅音) -> 「atinL」 + 「ma」 + 「aaaa」= 「atinLmaaaaa」
// 【复杂度分析】
// 时间复杂度：O(n + k^2)，其中 n 为原句长度，k 为单词个数，第 i 个单词追加 i 个「a」总长为 O(k^2)。
// 空间复杂度：O(n + k^2)，用于存放拆分和改写后的结果字符串。
// ============================================================================

use std::collections::HashSet;
impl Solution {
    pub fn to_goat_latin(sentence: String) -> String {
        let set: HashSet<char> = ['a', 'e', 'i', 'o', 'u'].into_iter().collect();
        sentence
            // 按空白分割单词并附带 0-based 下标
            .split_whitespace()
            .enumerate()
            .map(|(i, s)| {
                let first = char::from(s.as_bytes()[0]);
                // 转小写检查首字符是否为元音，辅音则将首字节拼接到尾部
                let mut res = if set.contains(&first.to_ascii_lowercase()) {
                    s.to_string()
                } else {
                    s[1..].to_string() + &first.to_string()
                };
                // 在词尾追加「ma」以及 i + 1 个「a」，最后用空格连接
                res.push_str("ma");
                res.push_str(&"a".repeat(i + 1));
                res
            })
            .into_iter()
            .collect::<Vec<String>>()
            .join(" ")
    }
}
