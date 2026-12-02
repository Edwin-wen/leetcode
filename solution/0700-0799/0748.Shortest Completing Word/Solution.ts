// ============================================================================
// 748. 最短补全词 - 方法一：字母频次统计
//
// 【算法思路】
// 先用长度为 26 的数组（或哈希计数）cnt 统计 licensePlate 中所有英文字母（统一转为小写，忽略数字与空格）的出现次数。
// 再顺序遍历 words 中的每个单词 w：若当前已找到候选答案 ans 且 w.length >= ans.length，由于题目要求最短且靠前，直接跳过该单词无需统计。
// 否则统计 w 的各字母频次 t，检查是否对全部 26 个字母都满足 t[i] >= cnt[i]；若完全覆盖则更新 ans = w。
//
// 【图示推演】
// licensePlate = 「1s3 PSt」 -> cnt: {'s': 2, 'p': 1, 't': 1}
// words = [「step」, 「steps」, 「stripe」, 「stepple」]
// 「step」: {'s':1, 't':1, 'e':1, 'p':1} -> 缺 1 个 's', 不满足
// 「steps」: {'s':2, 't':1, 'e':1, 'p':1} -> 全覆盖, ans = 「steps」(长度 5)
// 「stripe」(6 >= 5) 跳过, 「stepple」(7 >= 5) 跳过 -> 返回 「steps」
//
// 【复杂度分析】
// 时间复杂度 O(L_p + sum(L_w) + n * |Sigma|)，空间复杂度 O(|Sigma|)，其中 |Sigma| = 26。
// ============================================================================

function shortestCompletingWord(licensePlate: string, words: string[]): string {
    const cnt: number[] = Array(26).fill(0);
    // 将 licensePlate 中的字母转为小写后计入 26 维频次表 cnt
    for (const c of licensePlate) {
        const i = c.toLowerCase().charCodeAt(0) - 97;
        if (0 <= i && i < 26) {
            ++cnt[i];
        }
    }
    let ans = '';
    for (const w of words) {
        // 当前词不比已有答案更短时直接跳过以兼顾最短与最先
        if (ans.length && ans.length <= w.length) {
            continue;
        }
        const t = Array(26).fill(0);
        for (const c of w) {
            ++t[c.charCodeAt(0) - 97];
        }
        let ok = true;
        // 检查 26 个字母频次是否全面覆盖车牌需求
        for (let i = 0; i < 26; ++i) {
            if (t[i] < cnt[i]) {
                ok = false;
                break;
            }
        }
        if (ok) {
            ans = w;
        }
    }
    return ans;
}
