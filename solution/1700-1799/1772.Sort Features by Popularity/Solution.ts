// ============================================================================
// 1772. 按受欢迎程度排列功能 - 方法一：哈希表 + 自定义排序
//
// 【算法思路】
// 同一条回复中多次出现同一个单词只计 1 次流行度，因此对每条回复分词后先用哈希集合去重，再累加到计数哈希表 cnt 中。
// 随后按 cnt[word] 从大到小对 features 进行稳定排序（或对下标排序，次数相同时按原下标升序）。
//
// 【图示推演】
// 以 features = [「cooler」,「lock」,「touch」] 为例：
//   回复 1 去重：{「i」,「like」,「cooler」} -> cnt[cooler]=1
//   回复 2 去重：{「lock」,「touch」,「cool」} -> cnt[lock]=1, cnt[touch]=1
//   回复 3 去重：{「locker」,「like」,「touch」} -> cnt[touch]=2
//   稳定降序排序 -> [「touch」(2), 「cooler」(1), 「lock」(1)]
//
// 【复杂度分析】
// 时间复杂度：O(L + n log n)，其中 L 为 responses 总字符长度，n 为 features 长度。
// 空间复杂度：O(L + n)，用于存储分词集合、计数哈希表及排序索引。
// ============================================================================

function sortFeatures(features: string[], responses: string[]): string[] {
    const cnt: Map<string, number> = new Map();
    for (const s of responses) {
        const vis: Set<string> = new Set();
        for (const w of s.split(' ')) {
            // 单条回复内已统计过的单词直接跳过，避免重复计数
            if (vis.has(w)) {
                continue;
            }
            vis.add(w);
            cnt.set(w, (cnt.get(w) || 0) + 1);
        // 累加该单词在回复中出现的条数
        }
    }
    const n = features.length;
    const idx: number[] = Array.from({ length: n }, (_, i) => i);
    idx.sort((i, j) => {
        const x = cnt.get(features[i]) || 0;
        const y = cnt.get(features[j]) || 0;
        // 按流行度降序排列，次数相同时按原下标升序
        return x === y ? i - j : y - x;
    });
    return idx.map(i => features[i]);
}
