// ============================================================================
// 907. 子数组的最小值之和 - 方法一：单调栈
//
// 【题目描述】
// 给定一个整数数组 arr，找到 min(b) 的总和，其中 b 的范围为 arr 的每个（连续）子数组。
//
// 由于答案可能很大，因此 返回答案模 10^9 + 7 。
//
// 示例 1：
//
// 输入：arr = [3,1,2,4]
// 输出：17
// 解释：
// 子数组为 [3]，[1]，[2]，[4]，[3,1]，[1,2]，[2,4]，[3,1,2]，[1,2,4]，[3,1,2,4]。
// 最小值为 3，1，2，4，1，1，2，1，1，1，和为 17。
//
// 示例 2：
//
// 输入：arr = [11,81,94,43,3]
// 输出：444
//
// 提示：
//
// - 1
//
// - 1
//
// 【算法思路】
// 1. 采用贡献法：统计每个元素 arr[i] 作为最小值出现在多少个连续子数组中，将其贡献累加取模。
// 2. 使用单调递增栈分别求每个位置 i 左侧第一个严格小于 arr[i] 的下标 left[i]（默认 -1），以及右侧第一个小于等于 arr[i] 的下标 right[i]（默认 n）。
// 3. 一侧取严格小于、另一侧取小于等于，可确保包含重复最小值元素的子数组仅被唯一一个位置统计，避免重复计算。
// 4. 元素 arr[i] 的贡献次数为 (i - left[i]) * (right[i] - i)，总和为 sum((i - left[i]) * (right[i] - i) * arr[i]) % (10^9 + 7)。
//
// 【图示推演】
// 以 arr = [3, 1, 2, 4] 为例：
//   i=0 (3): left=-1, right=1 -> 贡献 (0-(-1))*(1-0)*3 = 3
//   i=1 (1): left=-1, right=4 -> 贡献 (1-(-1))*(4-1)*1 = 6
//   i=2 (2): left=1,  right=4 -> 贡献 (2-1)*(4-2)*2    = 4
//   i=3 (4): left=2,  right=4 -> 贡献 (3-2)*(4-3)*4    = 4
//   总和 = 3 + 6 + 4 + 4 = 17。
//
// 【复杂度分析】
// - 时间复杂度：O(n)，左右各扫描一次，每个下标最多入栈出栈各一次。
// - 空间复杂度：O(n)，用于存储 left、right 数组及单调栈。
// ============================================================================

use std::collections::VecDeque;

impl Solution {
    pub fn sum_subarray_mins(arr: Vec<i32>) -> i32 {
        let n = arr.len();
        let mut left = vec![-1; n];
        let mut right = vec![n as i32; n];
        let mut stk: VecDeque<usize> = VecDeque::new();

        for i in 0..n {
            // 维护严格递增栈，弹出 >= arr[i] 的下标以找左侧第一个更小元素
            while !stk.is_empty() && arr[*stk.back().unwrap()] >= arr[i] {
                stk.pop_back();
            }
            if let Some(&top) = stk.back() {
                left[i] = top as i32;
            }
            stk.push_back(i);
        }

        stk.clear();
        for i in (0..n).rev() {
            // 维护非递减栈，弹出 > arr[i] 的下标以找右侧第一个小于等于元素
            while !stk.is_empty() && arr[*stk.back().unwrap()] > arr[i] {
                stk.pop_back();
            }
            if let Some(&top) = stk.back() {
                right[i] = top as i32;
            }
            stk.push_back(i);
        }

        let MOD = 1_000_000_007;
        let mut ans: i64 = 0;
        for i in 0..n {
            // 累加 arr[i] 作为子数组最小值的总贡献并取模
            ans += ((((right[i] - (i as i32)) * ((i as i32) - left[i])) as i64) * (arr[i] as i64))
                % MOD;
            ans %= MOD;
        }
        ans as i32
    }
}
