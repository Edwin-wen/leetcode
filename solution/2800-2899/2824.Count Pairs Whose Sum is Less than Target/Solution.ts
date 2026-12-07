// ============================================================================
// 2824. 统计和小于目标的下标对数目 - 方法一：排序 + 二分查找
//
// 【算法思路】
// 两数之和与元素在原数组中的相对顺序无关，因此可以先将数组 nums 升序排序。
// 枚举右端点下标 j，在有序前缀 [0, j) 中使用二分查找（lower_bound）定位第一个大于等于 target - nums[j] 的位置 i。
// 则区间 [0, i) 内的所有下标均满足 nums[k] + nums[j] < target，将 i 累加到答案中。
//
// 【图示推演】
// nums = [-1, 1, 2, 3, 1], target = 2 -> 排序后 [-1, 1, 1, 2, 3]
// j=1(1): 在 [-1] 中找 >= 1 -> i=1 -> ans += 1
// j=2(1): 在 [-1,1] 中找 >= 1 -> i=1 -> ans += 1
// j=3(2): 在 [-1,1,1] 中找 >= 0 -> i=1 -> ans += 1
// j=4(3): 在 [-1,1,1,2] 中找 >= -1 -> i=0 -> ans += 0。总计 3
//
// 【复杂度分析】
// 时间复杂度 O(n log n)，空间复杂度 O(log n)（排序栈空间），其中 n 为数组长度。
// ============================================================================

function countPairs(nums: number[], target: number): number {
    // 升序排序后，对每个右端点可在有序前缀中二分计数
    nums.sort((a, b) => a - b);
    let ans = 0;
    const search = (x: number, r: number): number => {
        let l = 0;
        while (l < r) {
            const mid = (l + r) >> 1;
            // 收缩右边界寻找左起第一个大于等于 x 的下标
            if (nums[mid] >= x) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    };
    for (let j = 0; j < nums.length; ++j) {
        // 在 [0, j) 中二分查找首个 >= target - nums[j] 的位置
        const i = search(target - nums[j], j);
        ans += i;
    }
    return ans;
}
