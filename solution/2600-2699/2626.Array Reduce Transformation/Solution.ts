// ============================================================================
// 2626. 数组归约运算 - 方法一：迭代折叠
// 【题目描述】
// 给定一个整数数组 nums、一个 reducer 函数 fn 和一个初始值 init，返回通过依次对数组的每个元素执行 fn 函数得到的最终结果。
//
// 通过以下操作实现这个结果：val = fn(init, nums[0])，val = fn(val, nums[1])，val = fn(val, nums[2])，... 直到处理数组中的每个元素。然后返回 val 的最终值。
//
// 如果数组的长度为 0，则函数应返回 init。
//
// 请你在不使用内置数组方法的 Array.reduce 前提下解决这个问题。
//
// 示例 1：
//
// 输入：
// nums = [1,2,3,4]
// fn = function sum(accum, curr) { return accum + curr; }
// init = 0
// 输出：10
// 解释：
// 初始值为 init=0 。
// (0) + nums[0] = 1
// (1) + nums[1] = 3
// (3) + nums[2] = 6
// (6) + nums[3] = 10
// Val 最终值为 10。
//
// 示例 2：
//
// 输入：
// nums = [1,2,3,4]
// fn = function sum(accum, curr) { return accum + curr * curr; }
// init = 100
// 输出：130
// 解释：
// 初始值为 init=100 。
// (100) + nums[0]^2 = 101
// (101) + nums[1]^2 = 105
// (105) + nums[2]^2 = 114
// (114) + nums[3]^2 = 130
// Val 最终值为 130。
//
// 示例3:
//
// 输入：
// nums = []
// fn = function sum(accum, curr) { return 0; }
// init = 25
// 输出：25
// 解释：这是一个空数组，所以返回 init 。
//
// 提示：
//
// - 0 <= nums.length <= 1000
//
// - 0 <= nums[i] <= 1000
//
// - 0 <= init <= 1000
//
// 【算法思路】
// 题目禁止使用内置 Array.reduce，我们用变量 acc 维护累加器状态并初始化为 init。
// 按从左到右顺序遍历 nums，每次调用 fn(acc, x) 并将返回值写回 acc；若数组为空则循环不执行，直接返回 init。
// 【图示推演】
// 以 nums = [1, 2, 3, 4], fn = (a, b) => a + b, init = 0 为例：
//   初始: acc = 0
//   x = 1: acc = fn(0, 1) = 1
//   x = 2: acc = fn(1, 2) = 3
//   x = 3: acc = fn(3, 3) = 6 → x = 4: acc = fn(6, 4) = 10
// 【复杂度分析】
// 时间复杂度：O(n)，n 为数组长度，单次遍历每个元素并调用一次 fn。
// 空间复杂度：O(1)，仅使用单个累加器变量 acc。
// ============================================================================

type Fn = (accum: number, curr: number) => number;

function reduce(nums: number[], fn: Fn, init: number): number {
    // 将累加器初始化为给定初始值 init
    let acc: number = init;
    for (const x of nums) {
        // 按顺序将当前累加值与数组元素传入 fn 并更新累加器
        acc = fn(acc, x);
    }
    return acc;
}
