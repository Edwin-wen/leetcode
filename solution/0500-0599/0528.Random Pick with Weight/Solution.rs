// ============================================================================
// 528. 按权重随机选择 - 方法一：前缀和 + 二分查找
//
// 【题目描述】
// 给你一个 下标从 0 开始 的正整数数组 w ，其中 w[i] 代表第 i 个下标的权重。
//
// 请你实现一个函数 pickIndex ，它可以 随机地 从范围 [0, w.length - 1] 内（含 0 和 w.length - 1）选出并返回一个下标。选取下标 i 的 概率 为 w[i] / sum(w) 。
//
// - 例如，对于 w = [1, 3]，挑选下标 0 的概率为 1 / (1 + 3) = 0.25 （即，25%），而选取下标 1 的概率为 3 / (1 + 3) = 0.75（即，75%）。
//
// 示例 1：
//
// 输入：
// ["Solution","pickIndex"]
// [[[1]],[]]
// 输出：
// [null,0]
// 解释：
// Solution solution = new Solution([1]);
// solution.pickIndex(); // 返回 0，因为数组中只有一个元素，所以唯一的选择是返回下标 0。
//
// 示例 2：
//
// 输入：
// ["Solution","pickIndex","pickIndex","pickIndex","pickIndex","pickIndex"]
// [[[1,3]],[],[],[],[],[]]
// 输出：
// [null,1,1,1,1,0]
// 解释：
// Solution solution = new Solution([1, 3]);
// solution.pickIndex(); // 返回 1，返回下标 1，返回该下标概率为 3/4 。
// solution.pickIndex(); // 返回 1
// solution.pickIndex(); // 返回 1
// solution.pickIndex(); // 返回 1
// solution.pickIndex(); // 返回 0，返回下标 0，返回该下标概率为 1/4 。
//
// 由于这是一个随机问题，允许多个答案，因此下列输出都可以被认为是正确的:
// [null,1,1,1,1,0]
// [null,1,1,1,1,1]
// [null,1,1,1,0,0]
// [null,1,1,1,0,1]
// [null,1,0,1,0,0]
// ......
// 诸若此类。
//
// 提示：
//
// - 1 <= w.length <= 10^4
//
// - 1 <= w[i] <= 10^5
//
// - pickIndex 将被调用不超过 10^4 次
//
// 【算法思路】
// 将各下标的权重 w[i] 映射到数轴上连续的区间：构造长度为 n + 1 的前缀和数组 s，其中 s[0] = 0，s[i + 1] = s[i] + w[i]。
// 第 i 个下标独占的整数区间为 [s[i] + 1, s[i + 1]]，长度恰好为 w[i]，总区间为 [1, s[n]]。
// 每次调用 pickIndex 时，在 [1, s[n]] 内等概率随机取整数 x，并用二分查找定位满足 s[mid] >= x 的最小下标 mid，对应原数组下标即为 mid - 1。
//
// 【图示推演】
// 示例：w = [1, 3]，前缀和 s = [0, 1, 4]
// 数轴区间映射：x ∈ [1, 1] -> 命中 s[1]=1 -> 下标 0（概率 1/4）
//               x ∈ [2, 4] -> 命中 s[2]=4 -> 下标 1（概率 3/4）
// 若随机 x = 3：二分 [1, 2] 得 mid=1 (s[1]=1 < 3) -> left=2 -> 返回 2 - 1 = 1
//
// 【复杂度分析】
// - 时间复杂度：初始化构造前缀和 O(n)，每次 pickIndex 二分查找 O(log n)。
// - 空间复杂度：O(n)，需要长度为 n + 1 的前缀和数组。
// ============================================================================

use rand::{thread_rng, Rng};

struct Solution {
    sum: Vec<i32>,
}

/**
 * `&self` means the method takes an immutable reference.
 * If you need a mutable reference, change it to `&mut self` instead.
 */
impl Solution {
    fn new(w: Vec<i32>) -> Self {
        let n = w.len();
        let mut sum = vec![0; n + 1];
        for i in 1..=n {
            // 构造长度 n+1 的前缀和向量 sum
            sum[i] = sum[i - 1] + w[i - 1];
        }
        Self { sum }
    }

    fn pick_index(&self) -> i32 {
        // 在 [1, 总权重] 内随机生成一个整数 x
        let x = thread_rng().gen_range(1..=*self.sum.last().unwrap());
        let (mut left, mut right) = (1, self.sum.len() - 1);
        while left < right {
            // 二分查找首个满足 sum[mid] >= x 的位置
            let mid = (left + right) >> 1;
            if self.sum[mid] < x {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        // 扣除哨兵位偏移，返回对应原数组下标
        (left - 1) as i32
    }
}
