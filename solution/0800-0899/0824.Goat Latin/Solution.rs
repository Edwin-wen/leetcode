// ============================================================================
// 824. 山羊拉丁文 - 方法一：模拟
// 【题目描述】
// 给你一个由若干单词组成的句子 sentence ，单词间由空格分隔。每个单词仅由大写和小写英文字母组成。
//
// 请你将句子转换为 “山羊拉丁文（Goat Latin）”（一种类似于 猪拉丁文 - Pig Latin 的虚构语言）。山羊拉丁文的规则如下：
//
// - 如果单词以元音开头（'a', 'e', 'i', 'o', 'u'），在单词后添加"ma"。
//
// - 例如，单词 "apple" 变为 "applema" 。
//
// - 如果单词以辅音字母开头（即，非元音字母），移除第一个字符并将它放到末尾，之后再添加"ma"。
//
// - 例如，单词 "goat" 变为 "oatgma" 。
//
// - 根据单词在句子中的索引，在单词最后添加与索引相同数量的字母'a'，索引从 1 开始。
//
// - 例如，在第一个单词后添加 "a" ，在第二个单词后添加 "aa" ，以此类推。
//
// 返回将 sentence 转换为山羊拉丁文后的句子。
//
// 示例 1：
//
// 输入：sentence = "I speak Goat Latin"
// 输出："Imaa peaksmaaa oatGmaaaa atinLmaaaaa"
//
// 示例 2：
//
// 输入：sentence = "The quick brown fox jumped over the lazy dog"
// 输出："heTmaa uickqmaaa rownbmaaaa oxfmaaaaa umpedjmaaaaaa overmaaaaaaa hetmaaaaaaaa azylmaaaaaaaaa ogdmaaaaaaaaaa"
//
// 提示：
//
// - 1 <= sentence.length <= 150
//
// - sentence 由英文字母和空格组成
//
// - sentence 不含前导或尾随空格
//
// - sentence 中的所有单词由单个空格分隔
//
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
