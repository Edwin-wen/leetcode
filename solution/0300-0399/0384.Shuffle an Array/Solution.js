// ============================================================================
// 384. 打乱数组 - 方法一：Fisher–Yates 洗牌算法
//
// 【题目描述】
// 给你一个整数数组 nums ，设计算法来打乱一个没有重复元素的数组。打乱后，数组的所有排列应该是 等可能 的。
//
// 实现 Solution class:
//
// - Solution(int[] nums) 使用整数数组 nums 初始化对象
//
// - int[] reset() 重设数组到它的初始状态并返回
//
// - int[] shuffle() 返回数组随机打乱后的结果
//
// 示例 1：
//
// 输入
// ["Solution", "shuffle", "reset", "shuffle"]
// [[[1, 2, 3]], [], [], []]
// 输出
// [null, [3, 1, 2], [1, 2, 3], [1, 3, 2]]
//
// 解释
// Solution solution = new Solution([1, 2, 3]);
// solution.shuffle(); // 打乱数组 [1,2,3] 并返回结果。任何 [1,2,3]的排列返回的概率应该相同。例如，返回 [3, 1, 2]
// solution.reset(); // 重设数组到它的初始状态 [1, 2, 3] 。返回 [1, 2, 3]
// solution.shuffle(); // 随机返回数组 [1, 2, 3] 打乱后的结果。例如，返回 [1, 3, 2]
//
// 提示：
//
// - 1 <= nums.length <= 50
//
// - -10^6 <= nums[i] <= 10^6
//
// - nums 中的所有元素都是 唯一的
//
// - 最多可以调用 10^4 次 reset 和 shuffle
//
// 【算法思路】
// 构造时保存原始数组序列以便 reset() 恢复。
// 在 shuffle() 中使用经典 Fisher–Yates（Knuth）洗牌算法：
// 从 i = 0 到 n - 1 依次处理每个位置，每次从尚未确定位置的后缀区间 [i, n - 1] 中等概率随机选取下标 j，
// 并交换第 i 个与第 j 个元素。第 i 步有 n - i 种选择，总共有 n! 种等概率路径，恰好对应全排列的均匀分布。
//
// 【图示推演】
// 示例 nums = [1, 2, 3]：
//   i = 0：从 [0, 2] 随机选 j = 2，交换位置 0 与 2 -> [3, 2, 1]
//   i = 1：从 [1, 2] 随机选 j = 2，交换位置 1 与 2 -> [3, 1, 2]
//   i = 2：从 [2, 2] 随机选 j = 2，不变 -> 输出 [3, 1, 2]
//   调用 reset()：从初始副本恢复并返回 [1, 2, 3]。
//
// 【复杂度分析】
// 时间复杂度：初始化、reset、shuffle 均为 O(n)；空间复杂度：O(n)，用于保存原数组副本。
//
// 【语言实现说明】
// JS 版本中 this.nums 始终保持原始顺序不被修改，shuffle 每次先拷贝新数组 a 再原地洗牌，因此 reset 直接返回 this.nums。
// ============================================================================

/**
 * @param {number[]} nums
 */
const Solution = function (nums) {
    this.nums = nums || [];
};

/**
 * Resets the array to its original configuration and return it.
 * @return {number[]}
 */
Solution.prototype.reset = function () {
    // 由于 shuffle 不修改 this.nums，reset 直接返回原始数组即可
    return this.nums;
};

/**
 * Returns a random shuffling of the array.
 * @return {number[]}
 */
Solution.prototype.shuffle = function () {
    // 复制原数组副本 a 再洗牌，避免破坏初始状态
    let a = this.nums.slice();
    for (let i = 0; i < a.length; i++) {
        // 在后缀区间 [i, a.length - 1] 中随机选取索引 rand 进行交换
        let rand = Math.floor(Math.random() * (a.length - i)) + i;
        let tmp = a[i];
        a[i] = a[rand];
        a[rand] = tmp;
    }
    return a;
};

/**
 * Your Solution object will be instantiated and called as such:
 * var obj = Object.create(Solution).createNew(nums)
 * var param_1 = obj.reset()
 * var param_2 = obj.shuffle()
 */
