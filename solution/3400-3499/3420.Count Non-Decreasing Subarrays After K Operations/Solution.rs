// ============================================================================
// 3420. 统计 K 次操作以内得到非递减子数组的数目 - 方法一：单调队列 + 滑动窗口
//
// 【算法思路】
// 要使子数组 [l, r] 非递减，每个位置必须抬升至其左侧前缀最大值，且子数组越长所需代价单调不减，适合逆序枚举左端点 l 并维护最远合法右端点 r。
// 用单调递减双端队列 q 维护窗口 [l, r] 内的前缀最大值分段：向左加入 nums[l] 时，弹出队尾所有 <= nums[l] 的旧段，将对应区间的抬升增量 (x - nums[s]) * (end - s) 计入 cost。
// 当 cost > k 时，右端点 r 向左收缩，减去队首（即当前 r 所在段的前缀最大值）与 nums[r] 的差值；若队首下标等于 r 则弹出。最终累加 r - l + 1。
//
// 【图示推演】
// 逆序滑窗示意: nums = [6, 3, 1, 2, 4, 4], k = 7
//   l=2 (x=1): [1,2,4,4] cost=0, r=5 -> 贡献 4
//   l=1 (x=3): 合并 [1,2] 到 3，cost += (3-1)+(3-2) = 3 <= 7 -> 贡献 5
//   l=0 (x=6): 合并全段到 6，cost 超 7 -> 不断左移 r 直到 [6,3] 合法(cost=3)
// 累加各左端点合法右端个数得总答案 17。
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个下标至多入队和出队一次，右端点 r 至多左移 n 次。
// 空间复杂度：O(n)，用于存储双端队列 q。
// ============================================================================

use std::collections::VecDeque;

impl Solution {
    pub fn count_non_decreasing_subarrays(nums: Vec<i32>, k: i32) -> i64 {
        let n = nums.len();
        let mut q: VecDeque<usize> = VecDeque::new();
        let mut ans: i64 = 0;
        let mut cost: i64 = 0;
        let mut r = n as i64 - 1;
        let k = k as i64;
        for l in (0..n).rev() {
            let x = nums[l] as i64;
            // 弹出队尾不大于 x 的旧前缀最大值段，并累加整段抬升到 x 的代价
            while let Some(&s) = q.back() {
                if nums[s] as i64 > x {
                    break;
                }
                q.pop_back();
                let end = q.back().copied().map(|idx| idx as i64).unwrap_or(r + 1);
                cost += (x - nums[s] as i64) * (end - s as i64);
            }
            q.push_back(l);
            // 代价超过 k 时收缩右边界 r，退回队首前缀最大值在位置 r 的抬升代价
            while cost > k {
                let s = *q.front().unwrap();
                cost -= nums[s] as i64 - nums[r as usize] as i64;
                if s as i64 == r {
                    q.pop_front();
                }
                r -= 1;
            }
            // 当前左端点 l 对应合法右端点范围为 [l, r]，累加贡献
            ans += r - l as i64 + 1;
        }
        ans
    }
}
