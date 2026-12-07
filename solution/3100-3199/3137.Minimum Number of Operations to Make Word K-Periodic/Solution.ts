// ============================================================================
// 3137. K 周期字符串需要的最少操作次数 - 方法一：计数
//
// 【算法思路】
// 每次操作可用任意一个起始下标为 k 的倍数的长度为 k 的子串，去替换另一个同类型的长度为 k 的子串。
// 将 word 按步长 k 划分为 n / k 个子串块，为使所有块相同且替换次数最少，只需保留出现频次最高的子串块，将其余块全部替换为它，最少操作次数为 n / k - mx。
//
// 【图示推演】
// 示例：word = 「leetcodeleet」, k = 4 (n = 12, 共 3 块)
//   按步长 4 切分：[「leet」, 「code」, 「leet」]
//   哈希表计数：cnt[「leet」] = 2, cnt[「code」] = 1
//   最大频次 mx = 2
//   最少操作次数 = 12 / 4 - 2 = 1（将 「code」 替换为 「leet」）
//
// 【复杂度分析】
// 时间复杂度：O(n)，按步长 k 切分并哈希计数，每个字符处理一次。
// 空间复杂度：O(n)，哈希表存储所有不同的长度为 k 的子串。
// ============================================================================

function minimumOperationsToMakeKPeriodic(word: string, k: number): number {
    const cnt: Map<string, number> = new Map();
    const n: number = word.length;
    let mx: number = 0;
    for (let i = 0; i < n; i += k) {
        // 按步长 k 截取子串并更新哈希表计数与最大频次 mx
        const s = word.slice(i, i + k);
        cnt.set(s, (cnt.get(s) || 0) + 1);
        mx = Math.max(mx, cnt.get(s)!);
    }
    // 总块数减去出现最多的块数即为答案
    return Math.floor(n / k) - mx;
}
