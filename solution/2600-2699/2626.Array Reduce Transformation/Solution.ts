// ============================================================================
// 2626. 数组归约运算 - 方法一：迭代折叠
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
