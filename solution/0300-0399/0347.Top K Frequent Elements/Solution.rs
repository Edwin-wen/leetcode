// ============================================================================
// 347. 前 K 个高频元素 - 方法一：哈希表计数 + 小根堆
//
// 【算法思路】
// 首先遍历数组 nums，用哈希表 cnt 统计每个不同元素出现的频次。
// 随后维护一个大小为 k 的小根堆（按频次升序排列）：依次将 (频次, 元素) 压入堆中，若堆大小超过 k，则弹出堆顶频次最小的元素。
// 遍历完哈希表后，小根堆中留下的恰好是频次最高的 k 个元素。
//
// 【图示推演】
// 以 nums = [1, 1, 1, 2, 2, 3], k = 2 为例：
//   计数表 cnt = {1: 3, 2: 2, 3: 1}
//   入堆 (3, 1) -> [(3,1)]
//   入堆 (2, 2) -> [(2,2), (3,1)]
//   入堆 (1, 3) -> 堆大小 3 > 2, 弹出堆顶 (1,3) -> 剩余 [(2,2), (3,1)]
//   输出堆中元素: [2, 1]
//
// 【复杂度分析】
// 时间复杂度：O(n log k)，其中 n 为数组长度，统计频次 O(n)，维护大小为 k 的堆耗时 O(n log k)。
// 空间复杂度：O(n)，哈希表最多存储 n 个元素，小根堆占用 O(k)。
//
// 【语言实现说明】
// Rust 的 BinaryHeap 默认是大根堆，因此使用 std::cmp::Reverse 包装元组 (c, x) 将其转化为按频次升序的小根堆。
// ============================================================================

use std::cmp::Reverse;
use std::collections::{BinaryHeap, HashMap};

impl Solution {
    pub fn top_k_frequent(nums: Vec<i32>, k: i32) -> Vec<i32> {
        let mut cnt = HashMap::new();
        // 哈希表累计每个元素出现的次数
        for x in nums {
            *cnt.entry(x).or_insert(0) += 1;
        }
        let mut pq = BinaryHeap::with_capacity(k as usize);
        for (&x, &c) in cnt.iter() {
            // 用 Reverse 包装使 BinaryHeap 充当小根堆
            pq.push(Reverse((c, x)));
            // 堆长超过 k 时弹出最小频次元素
            if pq.len() > k as usize {
                pq.pop();
            }
        }
        // 解包取出前 k 个高频元素
        pq.into_iter().map(|Reverse((_, x))| x).collect()
    }
}
