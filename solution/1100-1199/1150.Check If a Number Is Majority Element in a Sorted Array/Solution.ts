// ============================================================================
// 1150. 检查一个数是否在数组中占绝大多数 - 方法一：二分查找
// 【算法思路】
// 数组 nums 非递减有序，target 若存在则必然占据一段连续区间 [left, right)。
// 通过两次二分查找分别定位第一个 ≥ target 的下标 left 与第一个 > target 的下标 right，若区间长度 right - left > n / 2 则占绝大多数。
// 【图示推演】
// 以 nums = [2, 4, 5, 5, 5, 5, 5, 6, 6], target = 5, n = 9 为例：
//   下标:  0  1  2  3  4  5  6  7  8
//   数值: [2, 4, 5, 5, 5, 5, 5, 6, 6]
//               ▲              ▲
//             left=2        right=7
//   出现次数 = 7 - 2 = 5 > 9 / 2 (4) -> 返回 true。
// 【复杂度分析】
// 时间复杂度：O(log n)，执行两次二分查找；空间复杂度：O(1)。
// ============================================================================

function isMajorityElement(nums: number[], target: number): boolean {
    // 二分模板：返回第一个 >= x 的下标
    const search = (x: number) => {
        let left = 0;
        let right = nums.length;
        while (left < right) {
            const mid = (left + right) >> 1;
            // 收缩右边界寻找最左满足条件的位置
            if (nums[mid] >= x) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    };
    // 分别求 target 与 target+1 的下界
    const left = search(target);
    const right = search(target + 1);
    // 比较出现次数与 n/2
    return right - left > nums.length >> 1;
}
