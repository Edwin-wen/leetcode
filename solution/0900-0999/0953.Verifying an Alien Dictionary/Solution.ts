// ============================================================================
// 953. 验证外星语词典 - 方法一：外星字母序映射校验
// 【算法思路】
// 先将外星字母表 order 映射为每个小写字母对应的秩（下标 0~25）。
// 按列（第 i 个字符位置）从左到右扫描所有单词，较短单词在该位视为 -1（最小）。若某列出现前一个单词的字符秩大于当前单词，说明逆序直接返回 false；若某列所有相邻单词均严格递增（valid 为 true），则后续列无需再比较，直接返回 true。
// 【图示推演】
// 例：words = [「word」, 「world」, 「row」]，order = 「world...」
// order 映射：w->0, o->1, r->2, l->3, d->4
// 比较 「word」 与 「world」：前 3 位相同，第 4 位 d(4) > l(3)
// 出现逆序，直接返回 false。
// 【复杂度分析】
// 时间复杂度：O(n * L)，n 为单词数、L 为单词最大长度。空间复杂度：O(1)，仅需长度为 26 的映射表。
//
// 【语言实现说明】
// 本文件采用逐对比较相邻单词的实现：用 Map 记录外星字母序，逐对比较相邻单词的首个不同字符及前缀长度。
// ============================================================================

function isAlienSorted(words: string[], order: string): boolean {
    const map = new Map();
    for (const c of order) {
        // 建立外星字母到顺序下标的 Map 映射
        map.set(c, map.size);
    }
    const n = words.length;
    for (let i = 1; i < n; i++) {
        const s1 = words[i - 1];
        const s2 = words[i];
        const m = Math.min(s1.length, s2.length);
        let isEqual = false;
        for (let j = 0; j < m; j++) {
            // 首个不同字符处前词大于后词，返回 false
            if (map.get(s1[j]) > map.get(s2[j])) {
                return false;
            }
            if (map.get(s1[j]) < map.get(s2[j])) {
                isEqual = true;
                break;
            }
        }
        // 若公共前缀相同且前词更长，则不符合字典序
        if (!isEqual && s1.length > s2.length) {
            return false;
        }
    }
    return true;
}
