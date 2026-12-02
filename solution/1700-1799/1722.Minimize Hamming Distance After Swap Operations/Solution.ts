// ============================================================================
// 1722. 执行交换操作后的最小汉明距离 - 方法一：并查集 + 哈希表
//
// 【算法思路】
// 由于同一连通分量内的任意两个下标都可以通过若干次交换实现元素互换，因此同一连通分量内的 source 元素可以任意重排。
// 1. 使用并查集将 allowedSwaps 中可互换的下标合并到同一连通分量。
// 2. 用哈希表 cnt[root][val] 统计每个连通分量内 source 中各元素值的出现次数。
// 3. 遍历 target：若 target[i] 在所属连通分量中的剩余次数减 1 后小于 0，说明无法通过重排匹配，汉明距离 ans 加 1。
//
// 【图示推演】
// 例：source = [1, 2, 3, 4], target = [2, 1, 4, 5], allowedSwaps = [[0, 1], [2, 3]]
//   并查集连通分量：分量 A = {0, 1}，分量 B = {2, 3}
//   统计 source 频次：cnt[A] = {1: 1, 2: 1}，cnt[B] = {3: 1, 4: 1}
//   匹配 target：
//     i=0 (2∈A): 扣减后 >= 0；i=1 (1∈A): 扣减后 >= 0
//     i=2 (4∈B): 扣减后 >= 0；i=3 (5∈B): 扣减后 = -1 < 0 -> ans++
//   最小汉明距离 = 1
//
// 【复杂度分析】
// - 时间复杂度：O((n + m) * alpha(n))，其中 n 为数组长度，m 为 allowedSwaps 长度，alpha 为反阿克曼函数。
// - 空间复杂度：O(n)，用于并查集数组和各连通分量的哈希表。
// ============================================================================

function minimumHammingDistance(
    source: number[],
    target: number[],
    allowedSwaps: number[][],
): number {
    const n = source.length;
    const p: number[] = Array.from({ length: n }, (_, i) => i);
    const find = (x: number): number => {
        if (p[x] !== x) {
            // 路径压缩查找连通分量根节点
            p[x] = find(p[x]);
        }
        return p[x];
    };
    for (const [a, b] of allowedSwaps) {
        // 合并可交换的下标对
        p[find(a)] = find(b);
    }
    const cnt: Map<number, Map<number, number>> = new Map();
    for (let i = 0; i < n; ++i) {
        const j = find(i);
        if (!cnt.has(j)) {
            cnt.set(j, new Map());
        }
        const m = cnt.get(j)!;
        // 统计各连通分量中 source 元素的频次
        m.set(source[i], (m.get(source[i]) ?? 0) + 1);
    }
    let ans = 0;
    for (let i = 0; i < n; ++i) {
        const j = find(i);
        const m = cnt.get(j)!;
        m.set(target[i], (m.get(target[i]) ?? 0) - 1);
        // 若 target[i] 在分量中次数不足，汉明距离加 1
        if (m.get(target[i])! < 0) {
            ++ans;
        }
    }
    return ans;
}
