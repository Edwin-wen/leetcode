// ============================================================================
// 3890. 可由多种立方和构造的整数 - 方法一：预处理 + 二分查找
// 【算法思路】
// 由于 n <= 10^9 且 1001^3 > 10^9，满足 a^3 + b^3 <= 10^9 的正整数对 (a, b)（a <= b）只需在 1 <= a <= b <= 1000 范围内枚举。
// 离线预处理出所有立方和的出现次数，筛选出出现次数大于 1 的好整数并升序存入数组 GOOD；每次查询时二分查找第一个大于 n 的下标 idx，直接返回前缀 GOOD[0..idx-1]。
// 【图示推演】
// 预处理阶段枚举 1 <= a <= b <= 1000：
//   1^3 + 12^3 = 1729, 9^3 + 10^3 = 1729 -> cnt[1729] = 2 > 1，加入 GOOD
//   2^3 + 16^3 = 4104, 9^3 + 15^3 = 4104 -> cnt[4104] = 2 > 1，加入 GOOD
//   查询 n = 4104：在有序数组 GOOD = [1729, 4104, 13832, ...] 中二分上界得 idx = 2，返回 [1729, 4104]
// 【复杂度分析】
// 时间复杂度：预处理 O(m^2 + k log k)（m = 1000），单次查询 O(log k + k)；空间复杂度：O(k)，k 为好整数个数。
// ============================================================================

const LIMIT = 1e9;

const GOOD: number[] = (() => {
    const cnt = new Map<number, number>();
    const cubes: number[] = Array.from({ length: 1001 }, (_, i) => i * i * i);

    for (let a = 1; a <= 1000; a++) {
        for (let b = a; b <= 1000; b++) {
            // 枚举 1 <= a <= b <= 1000 统计不超过 10^9 的立方和频次
            const x = cubes[a] + cubes[b];
            if (x > LIMIT) break;
            cnt.set(x, (cnt.get(x) ?? 0) + 1);
        }
    }

    const res: number[] = [];
    for (const [x, v] of cnt.entries()) {
        // 筛选出现次数大于 1 的好整数并升序保存
        if (v > 1) res.push(x);
    }

    res.sort((a, b) => a - b);
    return res;
})();

function findGoodIntegers(n: number): number[] {
    // 二分查找首个大于 n 的位置，返回对应前缀
    const idx = _.sortedLastIndex(GOOD, n);
    return GOOD.slice(0, idx);
}
