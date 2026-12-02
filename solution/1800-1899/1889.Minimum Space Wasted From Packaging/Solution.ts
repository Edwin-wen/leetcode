// ============================================================================
// 1889. 装包裹的最小浪费空间 - 方法一：排序 + 二分查找
//
// 【算法思路】
// 总浪费空间 = 所有箱子尺寸之和 - 所有包裹尺寸之和，因此只需最小化某供应商提供的箱子总空间。
// 先将 packages 升序排序。枚举每个供应商并将其箱子尺寸 box 升序排序；若最大箱子仍小于最大包裹则跳过。
// 维护待装箱包裹起点指针 i，从小到大遍历箱子尺寸 b，用二分查找（upper_bound）找到第一个大于 b 的包裹下标 j，则区间 [i, j-1] 的 j - i 个包裹均装入尺寸为 b 的箱子，累加 (j - i) * b 并更新 i = j。
//
// 【图示推演】
// 示例: packages = [2, 3, 5], boxes = [[4, 8], [2, 8]]
// 供应商 0 ([4, 8]): b=4 -> j=2(装2,3), s=2*4=8; b=8 -> j=3(装5), s=8+1*8=16
// 供应商 1 ([2, 8]): b=2 -> j=1(装2), s=2; b=8 -> j=3(装3,5), s=2+2*8=18
// 最小总箱子空间 ans = 16，浪费空间 = 16 - (2+3+5) = 6
//
// 【复杂度分析】
// - 时间复杂度：O(n log n + L log L + L log n)，其中 n 为包裹数，L 为所有供应商箱子总数。
// - 空间复杂度：O(log n + log L)，为排序所需的栈空间。
// ============================================================================

function minWastedSpace(packages: number[], boxes: number[][]): number {
    const n = packages.length;
    const inf = Infinity;
    packages.sort((a, b) => a - b);
    let ans = inf;
    for (const box of boxes) {
        box.sort((a, b) => a - b);
        // 最大箱子小于最大包裹时跳过该供应商
        if (packages[n - 1] > box[box.length - 1]) {
            continue;
        }
        let s = 0;
        let i = 0;
        for (const b of box) {
            // 二分查找从 i 开始第一个大于 b 的包裹下标 j
            const j = search(packages, b, i);
            s += (j - i) * b;
            i = j;
        }
        ans = Math.min(ans, s);
    // 最小总箱子空间减去包裹总和并取模
    }
    if (ans === inf) {
        return -1;
    }
    const s = packages.reduce((a, b) => a + b, 0);
    return (ans - s) % 1000000007;
}

function search(nums: number[], x: number, l: number): number {
    let r = nums.length;
    while (l < r) {
        const mid = (l + r) >> 1;
        if (nums[mid] > x) {
            r = mid;
        } else {
            l = mid + 1;
        }
    }
    return l;
}
