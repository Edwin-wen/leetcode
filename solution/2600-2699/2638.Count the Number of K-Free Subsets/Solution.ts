// ============================================================================
// 2638. 统计 K-Free 子集的总数 - 方法一：同余分组 + 动态规划
// 【算法思路】
// 两个数差值为 k 必然模 k 同余，因此不同余数组之间互不冲突，可先将 nums 升序排序后按 x % k 分组，最后把各组合法子集数相乘。
// 对每一组有序数组 arr，设 f[i] 表示前 i 个元素的 K-Free 子集数（f[0]=1, f[1]=2）：若 arr[i-1] - arr[i-2] == k，则相邻互斥，f[i] = f[i-1] + f[i-2]；否则无冲突，f[i] = f[i-1] * 2。
// 【图示推演】
// 以 nums = [2, 3, 5, 8], k = 5 为例：
//   排序并按 mod 5 分组: 余2→[2], 余3→[3, 8], 余0→[5]
//   组 [2]   : m=1 → f[1] = 2
//   组 [3, 8]: 8 - 3 == 5 冲突 → f[0]=1, f[1]=2, f[2]=1+2=3
//   组 [5]   : m=1 → f[1] = 2 → 总方案数 = 2 × 3 × 2 = 12
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序耗时 O(n log n)，分组与线性 DP 耗时 O(n)。
// 空间复杂度：O(n)，哈希表分组与 DP 数组共占用 O(n) 空间。
// ============================================================================

function countTheNumOfKFreeSubsets(nums: number[], k: number): number {
    // 按数值升序排序，保证同余组内有序
    nums.sort((a, b) => a - b);
    const g: Map<number, number[]> = new Map();
    for (const x of nums) {
        // 计算模 k 余数并将元素归入对应分组
        const y = x % k;
        if (!g.has(y)) {
            g.set(y, []);
        }
        g.get(y)!.push(x);
    }
    let ans: number = 1;
    for (const [_, arr] of g) {
        const m = arr.length;
        const f: number[] = new Array(m + 1).fill(1);
        f[1] = 2;
        for (let i = 2; i <= m; ++i) {
            // 相邻两数相差 k 时互斥，状态转移为 f[i-1]+f[i-2]，否则乘 2
            if (arr[i - 1] - arr[i - 2] === k) {
                f[i] = f[i - 1] + f[i - 2];
            } else {
                f[i] = f[i - 1] * 2;
            }
        }
        // 由乘法原理累乘各独立余数组的合法子集数
        ans *= f[m];
    }
    return ans;
}
