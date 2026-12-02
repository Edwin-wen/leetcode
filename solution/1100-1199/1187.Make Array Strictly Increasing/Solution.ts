// ============================================================================
// 1187. 使数组严格递增 - 方法一：动态规划 + 二分查找
// 【算法思路】
// 先对 arr2 排序去重，并在 arr1 首尾分别添加哨兵 -∞ 和 +∞。定义 f[i] 表示使前 i+1 个元素严格递增且 arr1[i] 不被替换的最小操作数，初始 f[0] = 0。
// 转移时：若 arr1[i-1] < arr1[i] 可直接从 f[i-1] 转移；否则二分找 arr2 中第一个 ≥ arr1[i] 的下标 j，枚举将 i 前面连续 k 个元素替换为 arr2[j-k..j-1]，若 arr1[i-k-1] < arr2[j-k] 则 f[i] = min(f[i], f[i-k-1] + k)。
// 【图示推演】
// 以 arr1 = [1, 5, 3, 6, 7], arr2 = [1, 2, 3, 4]（排序去重后）为例：
//   加哨兵 arr = [-∞, 1, 5, 3, 6, 7, +∞]
//   i=3(值 3): arr[2]=5>=3，二分 j=2(arr2[2]=3)，枚举 k=1: arr[1]=1 < arr2[1]=2
//   -> 将 5 替换为 2，f[3] = f[1] + 1 = 1，最终 f[6] = 1。
// 【复杂度分析】
// 时间复杂度：O(n * (log m + min(n, m)))；空间复杂度：O(n)。
// ============================================================================

function makeArrayIncreasing(arr1: number[], arr2: number[]): number {
    arr2.sort((a, b) => a - b);
    let m = 0;
    for (const x of arr2) {
        // 对排序后的 arr2 原地去重
        if (m === 0 || x !== arr2[m - 1]) {
            arr2[m++] = x;
        }
    }
    arr2 = arr2.slice(0, m);
    const inf = 1 << 30;
    arr1 = [-inf, ...arr1, inf];
    const n = arr1.length;
    const f: number[] = new Array(n).fill(inf);
    f[0] = 0;
    const search = (arr: number[], x: number): number => {
        let l = 0;
        let r = arr.length;
        while (l < r) {
            const mid = (l + r) >> 1;
            if (arr[mid] >= x) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    };
    for (let i = 1; i < n; ++i) {
        if (arr1[i - 1] < arr1[i]) {
            f[i] = f[i - 1];
        }
        // 二分找 arr2 中第一个 >= arr1[i] 的下标 j
        const j = search(arr2, arr1[i]);
        for (let k = 1; k <= Math.min(i - 1, j); ++k) {
            if (arr1[i - k - 1] < arr2[j - k]) {
                // 枚举连续替换 k 个位置为 arr2[j-k..j-1] 更新 f[i]
                f[i] = Math.min(f[i], f[i - k - 1] + k);
            }
        }
    }
    return f[n - 1] >= inf ? -1 : f[n - 1];
}
