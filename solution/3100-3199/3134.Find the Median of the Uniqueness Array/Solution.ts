// ============================================================================
// 3134. 找出唯一性数组的中位数 - 方法一：二分查找 + 双指针
//
// 【算法思路】
// 长度为 n 的数组共有 m = n*(n+1)/2 个非空子数组，唯一性数组的中位数是第 (m+1)/2 小的值。
// 不同元素个数不超过 mx 的子数组数量随 mx 单调递增，因此可对答案 mx 进行二分查找。判定函数 check(mx) 使用滑动窗口与哈希表，统计不同元素种类 <= mx 的子数组总数，一旦达到 (m+1)/2 即返回 true。
//
// 【图示推演】
// 示例：nums = [1, 2, 3], n = 3, m = 6, 中位数位置 = (6+1)/2 = 3
//   二分范围 [0, 3]：
//     mid = 1：滑动窗口统计不同元素 <= 1 的子数组
//       r=0:[1] (+1), r=1:[2] (+1), r=2:[3] (+1) -> 总计 k = 3 >= 3 -> check(1)=true，收缩 r=1
//     mid = 0：check(0)=false -> 收缩 l=1
//   循环结束，返回 l = 1
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，二分查找 O(log n) 次，每次双指针滑动窗口 O(n)。
// 空间复杂度：O(n)，哈希表 cnt 最多存储 n 个不同元素。
// ============================================================================

function medianOfUniquenessArray(nums: number[]): number {
    const n = nums.length;
    const m = Math.floor(((1 + n) * n) / 2);
    let [l, r] = [0, n];
    const check = (mx: number): boolean => {
        const cnt = new Map<number, number>();
        let [l, k] = [0, 0];
        for (let r = 0; r < n; ++r) {
            const x = nums[r];
            cnt.set(x, (cnt.get(x) || 0) + 1);
            // 不同元素数量超过 mx 时，移动左指针缩小窗口
            while (cnt.size > mx) {
                const y = nums[l++];
                cnt.set(y, cnt.get(y)! - 1);
                if (cnt.get(y) === 0) {
                    cnt.delete(y);
                }
            }
            // 累加当前右端点 r 对应的合法子数组个数
            k += r - l + 1;
            if (k >= Math.floor((m + 1) / 2)) {
                return true;
            }
        }
        return false;
    };
    // 二分查找最小的可行 mx 作为中位数
    while (l < r) {
        const mid = (l + r) >> 1;
        if (check(mid)) {
            r = mid;
        } else {
            l = mid + 1;
        }
    }
    return l;
}
