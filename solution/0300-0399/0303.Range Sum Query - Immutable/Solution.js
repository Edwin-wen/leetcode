// ============================================================================
// 303. 区域和检索 - 数组不可变 - 方法一：一维前缀和
//
// 【算法思路】
// 数组元素不可变且存在多次区间求和查询。若每次查询现场遍历累加需要 O(n) 时间，预处理前缀和可将单次查询降至 O(1)。
// 构造长度为 n + 1 的前缀和数组 s，其中 s[0] = 0，s[i + 1] = s[i] + nums[i] 表示前 i + 1 个元素之和。
// 查询闭区间 [left, right] 的元素和时，只需用前 right + 1 个元素之和减去前 left 个元素之和，即 s[right + 1] - s[left]。
//
// 【图示推演】
// 示例：nums = [-2, 0, 3, -5, 2, -1]
// 前缀和 s = [0, -2, -2, 1, -4, -2, -3]
// sumRange(0, 2) = s[3] - s[0] = 1 - 0 = 1
// sumRange(2, 5) = s[6] - s[2] = -3 - (-2) = -1
//
// 【复杂度分析】
// - 时间复杂度：初始化 O(n)，单次 sumRange 查询 O(1)。
// - 空间复杂度：O(n)，前缀和数组占用线性空间。
// ============================================================================

/**
 * @param {number[]} nums
 */
var NumArray = function (nums) {
    const n = nums.length;
    // 构造长度为 n + 1 的前缀和数组并初始化为 0
    this.s = Array(n + 1).fill(0);
    for (let i = 0; i < n; ++i) {
        // 线性递推填充前缀和
        this.s[i + 1] = this.s[i] + nums[i];
    }
};

/**
 * @param {number} left
 * @param {number} right
 * @return {number}
 */
NumArray.prototype.sumRange = function (left, right) {
    // 通过前缀和差分直接返回 [left, right] 总和
    return this.s[right + 1] - this.s[left];
};

/**
 * Your NumArray object will be instantiated and called as such:
 * var obj = new NumArray(nums)
 * var param_1 = obj.sumRange(left,right)
 */
