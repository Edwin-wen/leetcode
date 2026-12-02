// ============================================================================
// 1100. 长度为 K 的无重复字符子串 - 方法一：滑动窗口 + 哈希表
//
// 【算法思路】
// 维护一个长度为 k 的定长滑动窗口，并用哈希表 cnt 记录窗口内各字符的出现频次。若字符串长度小于 k 则直接返回 0。
// 窗口右移时，将新进入的右侧字符 s[i] 计数加 1，将离开的左侧字符 s[i - k] 计数减 1（归零则从哈希表中删除）；当且仅当哈希表中不同键的数量恰等于 k 时，说明窗口内无重复字符，答案加 1。
//
// 【图示推演】
// s = 「havefunonleetcode」, k = 5
//   [havef]: cnt={h:1,a:1,v:1,e:1,f:1}, size=5 == 5 -> ans=1
//   [avefu]: 'h'出 'u'进, size=5 == 5 -> ans=2
//   [vefun]: 'a'出 'n'进, size=5 == 5 -> ans=3
//   ... 遇到含重复字母的子串如 [funon] 时 size=4 < 5，不计入
// 最终满足条件的子串共 6 个
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(min(k, |Σ|))，其中 n 为字符串长度，|Σ| = 26 为字符集大小。
// ============================================================================

function numKLenSubstrNoRepeats(s: string, k: number): number {
    const n = s.length;
    // 若字符串总长小于 k，无法形成合法子串
    if (n < k) {
        return 0;
    }
    const cnt: Map<string, number> = new Map();
    // 构建初始长度为 k 的字符频次映射
    for (let i = 0; i < k; ++i) {
        cnt.set(s[i], (cnt.get(s[i]) ?? 0) + 1);
    }
    let ans = cnt.size === k ? 1 : 0;
    // 右滑窗口同步增减两端字符频次，键数为 k 即表明窗口内字符互异
    for (let i = k; i < n; ++i) {
        cnt.set(s[i], (cnt.get(s[i]) ?? 0) + 1);
        cnt.set(s[i - k], (cnt.get(s[i - k]) ?? 0) - 1);
        if (cnt.get(s[i - k]) === 0) {
            cnt.delete(s[i - k]);
        }
        ans += cnt.size === k ? 1 : 0;
    }
    return ans;
}
