// ============================================================================
// 1961. 检查字符串是否为数组前缀 - 方法一：遍历拼接
//
// 【算法思路】
// 1. s 为 words 的前缀字符串，意味着存在某个正整数 k，使 words[0..k-1] 顺次拼接后恰好等于 s。
// 2. 顺序遍历 words，不断累加已遍历单词（或其总长度）：若累计长度超过 |s|，说明不可能匹配，直接返回 false。
// 3. 若累计长度恰好等于 |s|，比较拼接结果与 s 是否相等即可；遍历完仍不足 |s| 则返回 false。
//
// 【图示推演】
// 示例：s = 「iloveleetcode」, words = [「i」, 「love」, 「leetcode」, 「apples」]
//   w = 「i」        -> 累计长度 1  < 13
//   w = 「love」     -> 累计长度 5  < 13
//   w = 「leetcode」 -> 累计长度 13 == 13 -> 拼接为 「iloveleetcode」 == s -> 返回 true
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为字符串 s 的长度，拼接与比较的字符总数不超过 n + max(|words[i]|)。
// 空间复杂度：O(n)，用于存储拼接后的临时字符串。
// ============================================================================

function isPrefixString(s: string, words: string[]): boolean {
    const t: string[] = [];
    const n = s.length;
    let m = 0;
    for (const w of words) {
        // 累加当前单词长度
        m += w.length;
        // 总长度超过 s 时提前返回 false
        if (m > n) {
            return false;
        }
        t.push(w);
        // 总长度恰好等于 s 时拼接并判断是否相等
        if (m === n) {
            return s === t.join('');
        }
    }
    return false;
}
