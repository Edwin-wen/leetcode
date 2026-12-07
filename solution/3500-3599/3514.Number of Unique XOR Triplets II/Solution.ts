// ============================================================================
// 3514. 不同 XOR 三元组的数目 II - 方法一：枚举
// 【算法思路】
// 异或满足交换律且允许重复选下标，因此等价于从 nums 中可重复任取三个数计算异或值的不同结果数。
// 设 M = max(nums)，任意两数或三数异或的结果均严格小于 2M，可用大小为 2M 的数组直接标记。
// 先两层循环枚举所有数对 (a, b) 标记 a ^ b 到布尔数组 st，再枚举所有已出现的 ab 与第三个元素 c，标记 ab ^ c 到数组 s，最后统计 s 中 1 的个数。
// 【图示推演】
// 以 nums = [1, 3] 为例，M = 3，开数组大小 mx = 3 << 1 = 6：
// 1. 两数异或标记 st：1^1=0, 1^3=2, 3^1=2, 3^3=0 -> st 中为 true 的下标为 {0, 2}
// 2. 三数异或标记 s ：ab=0 时 0^1=1, 0^3=3；ab=2 时 2^1=3, 2^3=1 -> s 中为 1 的下标为 {1, 3}
// 3. 统计 s 的总和为 2，即不同 XOR 三元组值为 {1, 3}
// 【复杂度分析】
// 时间复杂度：O(n^2 + M * n)，其中 n 为数组长度，M 为数组最大值。
// 空间复杂度：O(M)，需要两个长度为 2M 的标记数组。
// ============================================================================

function uniqueXorTriplets(nums: number[]): number {
    // 异或结果上界为 2 * max(nums)
    const mx = Math.max(...nums) << 1;

    const st = new Array<boolean>(mx).fill(false);
    for (const a of nums) {
        for (const b of nums) {
            // 记录所有两数异或值 a ^ b
            st[a ^ b] = true;
        }
    }

    const s = new Array<number>(mx).fill(0);
    for (let ab = 0; ab < mx; ab++) {
        if (st[ab]) {
            for (const c of nums) {
                // 将两数异或值与第三个数 c 异或并标记
                s[ab ^ c] = 1;
            }
        }
    }

    let ans = 0;
    for (const v of s) {
        // 累加不同三元组异或值总数
        ans += v;
    }
    return ans;
}
