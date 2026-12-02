// ============================================================================
// 81. 搜索旋转排序数组 II：二分查找
//
// 【算法思路】
// 旋转后的非降序数组至多被分为两段各自有序的区间，每次取中点 mid，通过比较 nums[mid] 与右端点 nums[r] 即可判断哪一侧必然有序。
// 若某侧有序且 target 落在该侧值域内，则将搜索范围收缩至该侧；否则收缩至另一侧。由于数组存在重复元素，当 nums[mid] == nums[r] 时无法判断哪一侧有序，只能令 r 减 1 逐步排除右端重复项。
//
// 【图示推演】
// 示例：nums = [2, 5, 6, 0, 0, 1, 2], target = 0
// 1) l=0, r=6 -> mid=3: nums[3]=0 < nums[6]=2 -> 右半 [4..6] 有序
//    判断 nums[3] < 0 <= nums[6] 不成立 -> 收缩至左半 r = mid = 3
// 2) l=0, r=3 -> mid=1: nums[1]=5 > nums[3]=0 -> 左半 [0..1] 有序
//    判断 nums[0]=2 <= 0 <= nums[1]=5 不成立 -> 收缩至右半 l = mid+1 = 2
// 3) l=2, r=3 -> mid=2: nums[2]=6 > nums[3]=0 -> 左半 [2..2] 有序
//    判断 nums[2]=6 <= 0 <= nums[2]=6 不成立 -> l = mid+1 = 3，循环结束
// 4) 检查 nums[3] == 0，返回 true
//
// 【复杂度分析】
// 时间复杂度：平均 O(log n)，最坏 O(n)（全数组元素相同时每次只能令 r 减 1）；空间复杂度：O(1)。
// ============================================================================

/**
 * @param {number[]} nums
 * @param {number} target
 * @return {boolean}
 */
var search = function (nums, target) {
    // 维护闭区间 [l, r]，确保目标值若存在必落在此区间内
    let [l, r] = [0, nums.length - 1];
    while (l < r) {
        const mid = (l + r) >> 1;
        // 左半段 [l, mid] 有序，判断 target 是否位于 [nums[l], nums[mid]]
        if (nums[mid] > nums[r]) {
            if (nums[l] <= target && target <= nums[mid]) {
                r = mid;
            } else {
                l = mid + 1;
            }
        // 右半段 [mid+1, r] 有序，判断 target 是否位于 (nums[mid], nums[r]]
        } else if (nums[mid] < nums[r]) {
            if (nums[mid] < target && target <= nums[r]) {
                l = mid + 1;
            } else {
                r = mid;
            }
        } else {
            // 中点与右端相等时无法分辨有序半区，令 r 左移一步
            --r;
        }
    }
    // 收敛到唯一候选位置 l，比较其值与 target
    return nums[l] === target;
};
