// ============================================================================
// 1592. 重新排列单词间的空格 - 方法一：字符串模拟
//
// 【算法思路】
// 1. 统计原字符串 text 中的空格总数 spaces，并按空白切分出所有单词列表 words。
// 2. 若仅包含 1 个单词，则将全部 spaces 个空格追加在该单词末尾。
// 3. 否则共有 m = words.length - 1 个间隔：每个间隔分配 cnt = spaces / m 个空格，剩余 mod = spaces % m 个空格追加到字符串末尾。
//
// 【图示推演】
// text = 「  practice   makes   perfect」
// spaces = 7, words = [「practice」, 「makes」, 「perfect」] (间隔数 m = 2)
// 每间隔空格 cnt = 7 / 2 = 3，末尾余数 mod = 7 % 2 = 1
// 拼接结果: 「practice   makes   perfect 」
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为字符串 text 的长度。
// - 空间复杂度：O(n)，用于存储切分后的单词与拼接结果。
// ============================================================================

function reorderSpaces(text: string): string {
    const spaces = (text.match(/ /g) || []).length;
    const words = text.split(/\s+/).filter(Boolean);
    if (words.length === 1) {
        // 仅有一个单词时，所有空格全部放在末尾
        return words[0] + ' '.repeat(spaces);
    }
    // 计算相邻单词间均分的空格数 cnt 与末尾余数 mod
    const cnt = Math.floor(spaces / (words.length - 1));
    const mod = spaces % (words.length - 1);
    const result = words.join(' '.repeat(cnt));
    return result + ' '.repeat(mod);
}
