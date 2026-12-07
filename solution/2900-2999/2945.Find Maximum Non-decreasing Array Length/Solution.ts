// ============================================================================
// 2945. 找到最大非递减数组的长度 - 方法一：前缀和 + 动态规划 + 二分查找
//
// 【算法思路】
// 将原数组划分为尽量多的连续子数组，使各段之和非递减。设 f[i] 为前 i 个元素的最大段数，pre[i] 记录使前 i 个元素达到最大段数且最后一段和最小时、最后一段的前驱右端点（越靠右越好）。
// 对于当前位置 i，先取 pre[i] = max(pre[i], pre[i - 1]) 继承更优前驱并得 f[i] = f[pre[i]] + 1；下一段 [i+1..j] 需满足 s[j] - s[i] >= s[i] - s[pre[i]]，即 s[j] >= 2 * s[i] - s[pre[i]]，二分找到最小下标 j 并更新 pre[j] = i。
//
// 【图示推演】
// 以 nums = [4, 3, 2, 6] 为例，前缀和 s = [0, 4, 7, 9, 15]：
//   i=1: pre[1]=0, f[1]=1, 需 s[j] >= 2*4-0=8 -> j=3, pre[3]=1
//   i=2: pre[2]=0, f[2]=1, 需 s[j] >= 2*7-0=14 -> j=4, pre[4]=2
//   i=3: pre[3]=1, f[3]=f[1]+1=2, 需 s[j] >= 2*9-4=14 -> j=4, pre[4]=3
//   i=4: pre[4]=3, f[4]=f[3]+1=3 -> 对应划分 [4], [3, 2], [6]，返回 3
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为数组长度，每次迭代执行一次前缀和二分查找。
// 空间复杂度：O(n)，用于存储前缀和数组 s、DP 数组 f 和前驱数组 pre。
// ============================================================================

function findMaximumLength(nums: number[]): number {
    const n = nums.length;
    const f: number[] = Array(n + 1).fill(0);
    const pre: number[] = Array(n + 2).fill(0);
    const s: number[] = Array(n + 1).fill(0);
    for (let i = 1; i <= n; ++i) {
        s[i] = s[i - 1] + nums[i - 1];
    }
    const search = (nums: number[], x: number): number => {
        let [l, r] = [0, nums.length];
        while (l < r) {
            const mid = (l + r) >> 1;
            if (nums[mid] >= x) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    };
    for (let i = 1; i <= n; ++i) {
        // 维护前缀最大前驱下标，保证最后一段元素和尽可能小
        pre[i] = Math.max(pre[i], pre[i - 1]);
        // 由最优前驱转移得到前 i 个元素的最大非递减段数
        f[i] = f[pre[i]] + 1;
        // 二分查找满足下一段和 >= 当前段和的最小右端点 j
        const j = search(s, s[i] * 2 - s[pre[i]]);
        pre[j] = i;
    }
    return f[n];
}
