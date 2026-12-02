// ============================================================================
// 2067. 等计数子串的数量 - 方法一：枚举 + 滑动窗口
// 【算法思路】
// 等计数子串中每种出现的字母恰好出现 count 次，且字符集仅含 26 个小写字母。
// 因此可以枚举子串中不同字母的种类数 i ∈ [1, 26]，此时合法子串的长度固定为 k = i * count。
// 对每个固定长度 k 在字符串 s 上维护滑动窗口，并用 cnt 记录各字母频次、t 记录频次恰为 count 的字母种类数；
// 字符进出窗口时同步更新 cnt 与 t，当 i == t 时说明当前窗口内恰好有 i 种字母且每种均出现 count 次，答案加一。
// 【图示推演】
// 示例: s = 「aaabcbbcc」, count = 3, n = 9
// i = 1, k = 3: 窗口 [0..2]=「aaa」 -> cnt[a]=3, t=1 == i -> ans=1
// i = 2, k = 6: 窗口 [3..8]=「bcbbcc」 -> cnt[b]=3, cnt[c]=3, t=2 == i -> ans=2
// i = 3, k = 9: 窗口 [0..8]=「aaabcbbcc」 -> cnt[a]=cnt[b]=cnt[c]=3, t=3 == i -> ans=3
// 最终返回 ans = 3
// 【复杂度分析】
// 时间复杂度：O(n * C)，其中 n 为字符串 s 的长度，C = 26 为字符集大小。
// 空间复杂度：O(C)，仅需大小为 26 的计数数组。
// ============================================================================

/**
 * @param {string} s
 * @param {number} count
 * @return {number}
 */
var equalCountSubstrings = function (s, count) {
    const n = s.length;
    let ans = 0;
    // 枚举子串的字母种类数 i，窗口长度锁定为 k = i * count
    for (let i = 1; i < 27 && i * count <= n; ++i) {
        const k = i * count;
        const cnt = Array(26).fill(0);
        let t = 0;
        for (let j = 0; j < n; ++j) {
            const a = s.charCodeAt(j) - 97;
            // 右端点字符入窗，频次变为 count 时 t+1，变为 count+1 时 t-1
            t += ++cnt[a] === count ? 1 : 0;
            t -= cnt[a] === count + 1 ? 1 : 0;
            // 窗口超出 k 时将左端点字符移出窗口，并相应维护 t
            if (j >= k) {
                const b = s.charCodeAt(j - k) - 97;
                t += --cnt[b] === count ? 1 : 0;
                t -= cnt[b] === count - 1 ? 1 : 0;
            }
            // 当 i === t 时，当前长度为 k 的窗口是等计数子串
            ans += i === t ? 1 : 0;
        }
    }
    return ans;
};
