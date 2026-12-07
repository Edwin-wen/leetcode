// ============================================================================
// 3267. 统计近似相等数对 II - 方法一：排序 + 枚举
// 【算法思路】
// 与 I 相同，先将 nums 升序排序以保证大数交换产生前导零后能匹配到已遍历的较小数。
// 由于允许至多两次交换，对当前元素 x 的十进制串：先枚举第一对数位 (i, j) 交换并记录可达整数，再在其基础上枚举第二对数位 (p, q)（从 i+1 起避免重复枚举）交换并记录，全部存入去重集合 vis，最后累加 vis 中各值在计数表 cnt 中的频次。
// 【图示推演】
// 以 nums = [213, 1023, 2130, 2310]（已排序）为例：
// x=213 -> cnt={213:1}
// x=1023 -> 两次交换可得 0213=213，命中 cnt[213] -> ans += 1
// x=2310 -> 一次交换得 2130，两次交换得 1023 与 213 -> 命中 3 个，总计 4 对。
// 【复杂度分析】
// 时间复杂度 O(n (log n + log^5 M))，空间复杂度 O(n + log^4 M)，其中 M = max(nums)。
// ============================================================================

function countPairs(nums: number[]): number {
    // 先升序排序以正确匹配带前导零的近似相等数对
    nums.sort((a, b) => a - b);
    let ans = 0;
    const cnt = new Map<number, number>();

    for (const x of nums) {
        const vis = new Set<number>();
        vis.add(x);
        const s = x.toString().split('');

        for (let j = 0; j < s.length; j++) {
            for (let i = 0; i < j; i++) {
                // 枚举第一次数位交换并存入去重集合 vis
                [s[i], s[j]] = [s[j], s[i]];
                vis.add(+s.join(''));
                for (let q = i + 1; q < s.length; ++q) {
                    for (let p = i + 1; p < q; ++p) {
                        // 在第一次交换基础上枚举第二次交换并记录全部可达整数
                        [s[p], s[q]] = [s[q], s[p]];
                        vis.add(+s.join(''));
                        [s[p], s[q]] = [s[q], s[p]];
                    }
                }
                [s[i], s[j]] = [s[j], s[i]];
            }
        }

        for (const y of vis) {
            ans += cnt.get(y) || 0;
        }
        cnt.set(x, (cnt.get(x) || 0) + 1);
    }

    return ans;
}
