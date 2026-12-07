// ============================================================================
// 3297. 统计重新排列后包含另一个字符串的子字符串数目 I - 方法一：滑动窗口
// 【题目描述】
// 给你两个字符串 word1 和 word2 。
//
// 如果一个字符串 x 重新排列后，word2 是重排字符串的 前缀 ，那么我们称字符串 x 是 合法的 。
//
// 请你返回 word1 中 合法 子字符串 的数目。
//
// 示例 1：
//
// 输入：word1 = "bcca", word2 = "abc"
//
// 输出：1
//
// 解释：
//
// 唯一合法的子字符串是 "bcca" ，可以重新排列得到 "abcc" ，"abc" 是它的前缀。
//
// 示例 2：
//
// 输入：word1 = "abcabc", word2 = "abc"
//
// 输出：10
//
// 解释：
//
// 除了长度为 1 和 2 的所有子字符串都是合法的。
//
// 示例 3：
//
// 输入：word1 = "abcabc", word2 = "aaabc"
//
// 输出：0
//
// 解释：
//
// - 1 <= word1.length <= 10^5
//
// - 1 <= word2.length <= 10^4
//
// - word1 和 word2 都只包含小写英文字母。
//
// 【算法思路】
// 子串重排后以 word2 为前缀，等价于子串中每种字符的出现次数均不少于 word2 中对应字符的出现次数。
// 使用滑动窗口维护窗口内各字符频次 win 及尚未达标的字符种数 need：右端扩张使某字符刚达标时 need 减一；当 need == 0 时不断右移左指针 l 直至窗口不再覆盖，此时所有以 [0, l-1] 为起点、当前右端为终点的共 l 个子串均合法，累加 ans += l。
// 【图示推演】
// word1 = 「bcca」, word2 = 「abc」 (cnt={a:1, b:1, c:1}, need=3)
// r=0 ('b'): win={b:1}, need=2 -> ans += 0
// r=1 ('c'): win={b:1,c:1}, need=1 -> ans += 0
// r=2 ('c'): win={b:1,c:2}, need=1 -> ans += 0
// r=3 ('a'): win={a:1,b:1,c:2}, need=0 -> 缩左端 l=0('b') 后 need=1, l=1 -> ans += 1
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n = len(word1)，m = len(word2)，左右指针各遍历 word1 一次。
// 空间复杂度：O(|Σ|)，|Σ| = 26 为小写字母表大小。
// ============================================================================

function validSubstringCount(word1: string, word2: string): number {
    if (word1.length < word2.length) {
        return 0;
    }
    const cnt: number[] = Array(26).fill(0);
    let need: number = 0;
    for (const c of word2) {
        // 统计 word2 的字符频次与需要满足的字符种数 need
        if (++cnt[c.charCodeAt(0) - 97] === 1) {
            ++need;
        }
    }
    const win: number[] = Array(26).fill(0);
    let [ans, l] = [0, 0];
    for (const c of word1) {
        const i = c.charCodeAt(0) - 97;
        // 右端字符恰好达标时递减 need
        if (++win[i] === cnt[i]) {
            --need;
        }
        // 窗口满足条件时不断右移左边界 l 直至失效
        while (need === 0) {
            const j = word1[l].charCodeAt(0) - 97;
            if (win[j] === cnt[j]) {
                ++need;
            }
            --win[j];
            ++l;
        }
        // 以 [0, l-1] 为起点的 l 个子串均合法，累加到答案
        ans += l;
    }
    return ans;
}
