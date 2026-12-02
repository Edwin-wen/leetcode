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

function toGoatLatin(sentence: string): string {
    return sentence
        .split(' ')
        .map((s, i) => {
            let startStr: string;
            // 用不区分大小写的正则判断首字母是否为元音，辅音则将首字母移到末尾
            if (/[aeiou]/i.test(s[0])) {
                startStr = s;
            } else {
                startStr = s.slice(1) + s[0];
            }
            // 拼接「ma」和 i + 1 个「a」，最后通过 join(' ') 组合句子
            return `${startStr}ma${'a'.repeat(i + 1)}`;
        })
        .join(' ');
}
