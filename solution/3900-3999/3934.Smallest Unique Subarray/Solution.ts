// ============================================================================
// 3934. 最短唯一子数组 - 方法二：二分查找 + 倍增
//
// 【算法思路】
// 最短唯一子数组长度具有单调性，可在 [1, n] 上二分答案。为避免哈希碰撞，采用倍增思想为所有长度为 2^k 的窗口分配精确编号 names[k][i]：第 0 层为原数组，第 k+1 层由相邻两段长度 2^k 的编号对 (names[k][i], names[k][i + 2^k]) 离散化得到。
// 判定任意长度 L 是否存在唯一子数组时，取 k = floor(log2(L))，每个窗口由前缀 2^k 与后缀 2^k 的编号对 (names[k][i], names[k][i + L - 2^k]) 唯一确定，统计该编号对频次，若存在频次为 1 则可行。
//
// 【图示推演】
// 示例：nums = [1, 1, 2, 2, 1]
// k=0 (长1): names[0] = [1, 1, 2, 2, 1]
// k=1 (长2): 配对 (1,1)->0, (1,2)->1, (2,2)->2, (2,1)->3 => names[1] = [0, 1, 2, 3]
// 判定 L=3 (k=1, shift=1): 编号对 (0,1), (1,2), (2,3) 频次均为 1 -> 可行
// 判定 L=1 (k=0, shift=0): 编号对 (1,1)x3, (2,2)x2 -> 不可行；最终二分得 2
//
// 【复杂度分析】
// 时间复杂度：O(n log n)（若使用排序离散化则为 O(n log^2 n)），倍增预处理 O(log n) 层，二分 O(log n) 次。
// 空间复杂度：O(n log n)，用于保存各层倍增窗口编号。
// ============================================================================

function smallestUniqueSubarray(nums: number[]): number {
    const n = nums.length;
    // 将两个小于 2^17 的编号编码为唯一数字键
    const key = (a: number, b: number): number => a * 2 ** 17 + b; // a pair of names as one exact number: every name is below 2^17
    const names: number[][] = [nums]; // names[k][i] is equal for equal windows of length 2^k starting at i
    // 倍增计算长度为 2^k 的窗口编号
    for (let half = 1; 2 * half <= n; half *= 2) {
        // blocks of 2, 4, 8, ... while they fit
        const ids = new Map<number, number>(); // pair of halves -> number of the whole window
        const block = names.at(-1)!,
            whole: number[] = [];
        for (let i = half; i < block.length; i++) {
            const pair = key(block[i - half], block[i]);
            if (!ids.has(pair)) ids.set(pair, ids.size);
            whole.push(ids.get(pair)!);
        }
        names.push(whole);
    }

    const found = (length: number): boolean => {
        // is some window of this length unique?
        // 取 k = floor(log2(length))，以首尾两段覆盖整个窗口并统计频次
        const k = 31 - Math.clz32(length); // its first 2^k elements and its last 2^k cover it
        const block = names[k],
            shift = length - 2 ** k,
            count = new Map<number, number>();
        for (let i = shift; i < block.length; i++) {
            const pair = key(block[i - shift], block[i]);
            count.set(pair, (count.get(pair) ?? 0) + 1);
        }
        return [...count.values()].includes(1);
    };

    let lo = 1,
        hi = n; // the first length that works is in lo..hi
    while (lo < hi) {
        const mid = (lo + hi) >> 1;
        if (found(mid)) hi = mid;
        else lo = mid + 1;
    }
    return lo;
}
