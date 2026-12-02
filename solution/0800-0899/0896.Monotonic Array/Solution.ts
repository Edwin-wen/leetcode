// ============================================================================
// 896. 单调数列 - 方法一：一次遍历
//
// 【算法思路】
// 数组是单调数列，当且仅当它不同时存在「严格上升」和「严格下降」的相邻元素对。
// 使用两个布尔标记 asc 和 desc，在一次遍历中逐对比较 nums[i - 1] 与 nums[i]。
// 若发现前者小于后者则置 asc = true，若前者大于后者则置 desc = true；一旦 asc 与 desc 同时为 true 即可提前返回 false，否则遍历结束后返回 true。
//
// 【图示推演】
// 1) nums = [1, 2, 2, 3]：
//    (1,2): asc=true; (2,2): 无变化; (2,3): asc=true -> 仅 asc=true，返回 true
// 2) nums = [1, 3, 2]：
//    (1,3): asc=true; (3,2): desc=true -> asc && desc 成立，提前返回 false
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(1)，其中 n 为数组长度。
// ============================================================================

function isMonotonic(nums: number[]): boolean {
    let [asc, desc] = [false, false];
    for (let i = 1; i < nums.length; ++i) {
        // 判断相邻元素是严格递增还是严格递减并置位标记
        if (nums[i - 1] < nums[i]) {
            asc = true;
        } else if (nums[i - 1] > nums[i]) {
            desc = true;
        }
        // 同时存在递增与递减时直接返回 false
        if (asc && desc) {
            return false;
        }
    }
    return true;
}
