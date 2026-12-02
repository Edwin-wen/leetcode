// ============================================================================
// 30. 串联所有单词的子串 - 方法一：哈希表 + 滑动窗口
//
// 【算法思路】
// 设 words 共有 n 个单词且每个长度均为 k，串联子串总长固定为 n * k。
// 由于每次只能整词移动步长 k，所有窗口起点按模 k 分成互不干扰的 k 组（余数 i = 0..k-1）。
// 对每组从 l = r = i 开始滑动窗口：右端每次读入一个长为 k 的词 t；若 t 不在目标频次表 cnt 中则整窗清零重置；若某词窗口计数超出目标频次，则不断右移左边界 l 弹出多余单词；当窗口宽度恰好为 n * k 时记录起点 l。
//
// 【图示推演】
// s = 「barfoothefoobarman」, words = [「foo」,「bar」] (n=2, k=3, cnt={foo:1, bar:1})
//   余数 i = 0 (按步长 3 切词: bar | foo | the | foo | bar | man):
//   r=0..3 「bar」: cnt1={bar:1}
//   r=3..6 「foo」: cnt1={bar:1, foo:1}, 窗宽 r-l=6 == n*k -> 记录 l=0
//   r=6..9 「the」: 不在 cnt 中 -> 清空 cnt1, l 跳至 r=9
//   r=9..15 「foo」「bar」: 依次入窗, 窗宽再次达 6 -> 记录 l=9
//
// 【复杂度分析】
// 时间复杂度：O(m * k)，共有 k 组滑动窗口，每组扫描 O(m ╱ k) 个单词，每次单词哈希操作均摊 O(k)。
// 空间复杂度：O(n * k)，哈希表最多存放 words 中的 n 个长度为 k 的单词。
// ============================================================================

function findSubstring(s: string, words: string[]): number[] {
    // 预处理目标单词数组 words 的频次表 cnt
    const cnt: Map<string, number> = new Map();
    for (const w of words) {
        cnt.set(w, (cnt.get(w) || 0) + 1);
    }
    const ans: number[] = [];
    const [m, n, k] = [s.length, words.length, words[0].length];
    // 枚举 0 到 k - 1 作为每组滑动窗口的起始偏移
    for (let i = 0; i < k; i++) {
        let [l, r] = [i, i];
        const cnt1: Map<string, number> = new Map();
        while (r + k <= m) {
            const t = s.substring(r, r + k);
            r += k;
            // 若当前词不在目标词表中，直接清空当前窗口状态并重设左边界
            if (!cnt.has(t)) {
                cnt1.clear();
                l = r;
                continue;
            }
            cnt1.set(t, (cnt1.get(t) || 0) + 1);
            // 持续向右收缩左边界，消除新加入单词 t 带来的次数溢出
            while (cnt1.get(t)! > cnt.get(t)!) {
                const w = s.substring(l, l + k);
                cnt1.set(w, cnt1.get(w)! - 1);
                if (cnt1.get(w) === 0) {
                    cnt1.delete(w);
                }
                l += k;
            }
            // 窗口中各单词均不超额且恰有 n 个词时，记录左端索引
            if (r - l === n * k) {
                ans.push(l);
            }
        }
    }
    return ans;
}
