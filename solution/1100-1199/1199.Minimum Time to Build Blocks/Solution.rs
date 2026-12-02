// ============================================================================
// 1199. 建造街区的最短时间 - 方法一：贪心 + 优先队列（哈夫曼合并）
// 【算法思路】
// 1. 逆向思考：把工人分裂并行建造等价转化为将两个街区合并为一个新街区，合并耗时为 split + max(a, b)。
// 2. 为使耗时大的街区尽量少经历 split 代价，用小根堆维护所有街区耗时，每次弹出最小的两个值 a <= b，合并为 b + split 后重新入堆，直至堆中只剩一个元素。
// 【图示推演】
// blocks = [1, 2, 3], split = 1
// 初始小根堆: [1, 2, 3]
// 弹出 1, 2 -> 合并为 max(1,2)+1 = 3 -> 堆变为 [3, 3]
// 弹出 3, 3 -> 合并为 max(3,3)+1 = 4 -> 仅剩 4，返回 4
// 【复杂度分析】
// 时间复杂度：O(n log n)，共进行 n - 1 次堆操作；空间复杂度：O(n)。
// ============================================================================

use std::cmp::Reverse;
use std::collections::BinaryHeap;

impl Solution {
    pub fn min_build_time(blocks: Vec<i32>, split: i32) -> i32 {
        let mut pq = BinaryHeap::new();

        for x in blocks {
            // 使用 Reverse 包装将 BinaryHeap 转为小根堆
            pq.push(Reverse(x));
        }

        while pq.len() > 1 {
            pq.pop();
            // 弹出最小两个耗时，合并为较大者加 split
            let new_element = pq.pop().unwrap().0 + split;
            pq.push(Reverse(new_element));
        }

        // 返回最终合并剩下的唯一耗时
        pq.pop().unwrap().0
    }
}
