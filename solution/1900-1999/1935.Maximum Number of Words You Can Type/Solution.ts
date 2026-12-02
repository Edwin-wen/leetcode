// ============================================================================
// 1935. 可以输入的最大单词数 - 方法一：布尔数组标记 + 分词检查
//
// 【算法思路】
// 先用长度为 26 的布尔数组（或哈希集合）s 标记所有已损坏的小写字母键。
// 按空格将 text 拆分为若干单词，逐个检查单词中的每个字符：若不含任何损坏字母，则该单词可完整输入，答案加一。
//
// 【图示推演】
// 以 text = 「hello world」, brokenLetters = 「ad」 为例：
//   损坏集合 s = {'a', 'd'}
//   单词 「hello」：无字符在 s 中 → 可输入 (+1)
//   单词 「world」：含损坏字符 'd' → 不可输入 (+0)  =>  返回 1。
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n 为 text 长度，m 为 brokenLetters 长度。
// 空间复杂度：O(|Σ|)，|Σ| = 26，用于标记损坏字母（分词若产生临时数组则额外占 O(n)）。
// ============================================================================

function canBeTypedWords(text: string, brokenLetters: string): number {
    const s: boolean[] = Array(26).fill(false);
    for (const c of brokenLetters) {
        // 用布尔数组标记所有损坏的字母键
        s[c.charCodeAt(0) - 'a'.charCodeAt(0)] = true;
    }
    let ans = 0;
    for (const w of text.split(' ')) {
        for (const c of w) {
            // 若单词包含损坏字母则先减一抵消后续 ++ans 并跳出
            if (s[c.charCodeAt(0) - 'a'.charCodeAt(0)]) {
                --ans;
                break;
            }
        }
        // 累加可完整输入的单词数
        ++ans;
    }
    return ans;
}
