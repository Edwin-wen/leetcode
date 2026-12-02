// ============================================================================
// 2009. 使数组连续的最少操作数 - 方法一：排序 + 去重 + 二分查找
//
// 【算法思路】
// 最终连续数组长度固定为 n，元素互不相同且极差为 n - 1，因此重复元素必须被替换；先对 nums 排序并去重，得到 m 个严格递增元素。
// 枚举去重后的 nums[i] 作为目标连续区间的左端点，则右端点上限为 nums[i] + n - 1。
// 通过二分查找定位第一个大于 nums[i] + n - 1 的下标 j，区间 [i, j) 内共有 j - i 个元素可原样保留，所需操作数为 n - (j - i)，取最小值即可。
//
// 【图示推演】
// 以 nums = [1, 2, 3, 5, 6] (n = 5) 为例，去重排序后仍为 [1, 2, 3, 5, 6]：
//   i=0(1): 上限 1+4=5 -> j=4(值6), 保留 4 个 -> 操作数 5-4 = 1
//   i=1(2): 上限 2+4=6 -> j=5(越界), 保留 4 个 -> 操作数 5-4 = 1
//   最少操作数 ans = 1
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为数组长度。
// 空间复杂度：O(log n) 或 O(n)（取决于原地去重或集合去重）。
// ============================================================================

function minOperations(nums: number[]): number {
    const n = nums.length;
    nums.sort((a, b) => a - b);
    let m = 1;
    for (let i = 1; i < n; ++i) {
        // 排序后原地去重，得到 m 个互不相同的递增元素
        if (nums[i] !== nums[i - 1]) {
            nums[m++] = nums[i];
        }
    }
    let ans = n;
    for (let i = 0; i < m; ++i) {
        // 二分查找首个大于 nums[i] + n - 1 的下标 j
        const j = search(nums, nums[i] + n - 1, i, m);
        // 用 n - (j - i) 更新最少操作数
        ans = Math.min(ans, n - (j - i));
    }
    return ans;
}

function search(nums: number[], x: number, left: number, right: number): number {
    while (left < right) {
        const mid = (left + right) >> 1;
        if (nums[mid] > x) {
            right = mid;
        } else {
            left = mid + 1;
        }
    }
    return left;
}
