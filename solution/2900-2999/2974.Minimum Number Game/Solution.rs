// ============================================================================
// 2974. 最小数字游戏 - 方法一：模拟 + 优先队列（小根堆）
//
// 【算法思路】
// 将所有元素加入小根堆 pq；每轮游戏连续弹出堆顶两个最小元素 a（Alice 移除）和 b（Bob 移除）。
// 按规则 Bob 先将 b 加入结果数组，Alice 再将 a 加入结果数组，重复直至堆为空。
//
// 【图示推演】
// 以 nums = [5, 4, 2, 3] 为例：
//   建小根堆：[2, 3, 4, 5]
//   第 1 轮：弹出 a=2, b=3 -> 依次追加 3, 2 -> arr = [3, 2]
//   第 2 轮：弹出 a=4, b=5 -> 依次追加 5, 4 -> arr = [3, 2, 5, 4]
//   返回 [3, 2, 5, 4]
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，建堆与 n 次弹出操作共耗时 O(n log n)。
// 空间复杂度：O(n)，小根堆存储全部元素。
// ============================================================================

use std::cmp::Reverse;
use std::collections::BinaryHeap;

impl Solution {
    pub fn number_game(nums: Vec<i32>) -> Vec<i32> {
        let mut pq = BinaryHeap::new();

        for &x in &nums {
            // 利用 Reverse 包装将最大堆转为小根堆
            pq.push(Reverse(x));
        }

        let mut ans = Vec::new();

        // 每轮弹出最小元素 a 与次小元素 b
        while let Some(Reverse(a)) = pq.pop() {
            if let Some(Reverse(b)) = pq.pop() {
                // 按先 b 后 a 的顺序写入结果数组
                ans.push(b);
                ans.push(a);
            }
        }

        ans
    }
}
