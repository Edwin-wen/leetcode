// ============================================================================
// 3763. 带阈值约束的最大总和 - 方法一：贪心 + 排序
//
// 【算法思路】
// 每一步 step 只能从未使用的下标中选择 threshold[i] <= step 的元素，且选完后 step 自增 1；为使总和最大，贪心策略是在每一步从当前所有已解锁的候选中取出最大值。
// 先将下标数组 idx 按 threshold[i] 升序排列，再维护一个有序集合或最大堆存储所有满足 threshold[idx[i]] <= step 的 nums[idx[i]]。
// 随着 step 从 1 递增，不断把新解锁的元素加入容器并弹出最大值累加到答案；一旦容器为空说明无法继续，直接结束循环。
//
// 【图示推演】
// 以 nums = [1, 10, 4, 2, 1, 6], threshold = [5, 1, 5, 5, 2, 2] 为例：
// 按阈值排序后的 (threshold, nums): (1,10), (2,1), (2,6), (5,1), (5,4), (5,2)
// step=1: 解锁 {10}       -> 取最大 10, ans=10, 剩余 {}
// step=2: 解锁 {1, 6}     -> 取最大 6,  ans=16, 剩余 {1}
// step=3: 无新解锁        -> 取最大 1,  ans=17, 剩余 {}
// step=4: 下一个阈值 5>4, 容器为空 -> 结束，返回 17。
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序与每个元素入队/出队一次均需 O(n log n)。
// 空间复杂度：O(n)，用于存储下标数组与有序集合/优先队列。
// ============================================================================

use std::cmp::Reverse;
use std::collections::BinaryHeap;

impl Solution {
    pub fn max_sum(nums: Vec<i32>, threshold: Vec<i32>) -> i64 {
        let n = nums.len();
        let mut idx: Vec<usize> = (0..n).collect();
        // 将下标按对应阈值升序排列
        idx.sort_by_key(|&i| threshold[i]);

        let mut pq = BinaryHeap::new();
        let mut ans: i64 = 0;
        let mut i = 0;
        let mut step = 1;

        loop {
            // 将所有阈值不超过当前步数的元素压入最大堆
            while i < n && threshold[idx[i]] <= step {
                pq.push(nums[idx[i]]);
                i += 1;
            }
            // 贪心弹出堆顶最大值累加，堆空则终止循环
            match pq.pop() {
                Some(x) => {
                    ans += x as i64;
                    step += 1;
                }
                None => break,
            }
        }

        ans
    }
}
