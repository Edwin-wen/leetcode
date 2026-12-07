// ============================================================================
// 901. 股票价格跨度 - 方法一：单调栈
// 【题目描述】
// 设计一种算法，收集某支股票的每日价格报价，并返回该股票当前日期的 价格跨度。
//
// 股票在某一天的 价格跨度 是指：从当天开始向前，连续的股票价格小于或等于当天价格的最大天数。
//
// - 例如，如果股票过去四天的价格为 [7,2,1,2]，今天的价格为 2，那么今天的价格跨度为 4，因为从今天开始向前，有连续 4 天的股票价格小于或等于 2。
//
// - 同样，如果股票过去四天的价格为 [7,34,1,2]，今天的价格为 8，那么今天的价格跨度为 3，因为从今天开始向前，有连续 3 天的股票价格小于或等于 8。
//
// 实现 StockSpanner 类：
//
// - StockSpanner() 初始化该类的对象。
//
// - int next(int price) 给定今天的股票价格 price，返回今天股票价格的 价格跨度。
//
// 示例 1：
//
// 输入
// ["StockSpanner", "next", "next", "next", "next", "next", "next", "next"]
// [[], [100], [80], [60], [70], [60], [75], [85]]
// 输出
// [null, 1, 1, 1, 2, 1, 4, 6]
//
// 解释
// StockSpanner stockSpanner = new StockSpanner();
// stockSpanner.next(100); // 返回 1
// stockSpanner.next(80); // 返回 1
// stockSpanner.next(60); // 返回 1
// stockSpanner.next(70); // 返回 2
// stockSpanner.next(60); // 返回 1
// stockSpanner.next(75); // 返回 4，因为包含今天在内的最后 4 天的价格都小于或等于今天的价格 75。
// stockSpanner.next(85); // 返回 6
//
// 约束条件：
//
// - 1 <= price <= 10^5
//
// - 最多会调用 10^4 次 next。
//
// 【算法思路】
// 1. 当日价格跨度等价于向左寻找第一个严格大于当日价格的股票，中间连续的天数即为跨度。
// 2. 维护一个从栈底到栈顶价格严格单调递减的栈，栈中存放二元组 (price, cnt)，分别表示价格与该价格对应的跨度。
// 3. 每次调用 next(price) 时，将所有栈顶价格 <= price 的元素出栈，并将其跨度累加到当日跨度 cnt 中，最后将 (price, cnt) 入栈。
// 【图示推演】
// 依次输入价格 [100, 80, 60, 70, 60, 75, 85]：
//   next(100): 栈 [(100,1)] -> 返回 1
//   next(80) : 栈 [(100,1), (80,1)] -> 返回 1
//   next(60) : 栈 [(100,1), (80,1), (60,1)] -> 返回 1
//   next(70) : 弹出 (60,1)，cnt=2，栈 [(100,1), (80,1), (70,2)] -> 返回 2
//   next(75) : 弹出 (60,1),(70,2)，cnt=4，栈 [(100,1), (80,1), (75,4)] -> 返回 4
// 【复杂度分析】
// 时间复杂度：均摊 O(1) 单次调用，总计 O(n)，每个价格最多入栈出栈各一次。
// 空间复杂度：O(n)，单调栈最多存储 n 个元素。
//
// 【语言实现说明】
// Rust 实现在栈底预置哨兵 (i32::MAX, -1)，从而在循环中无需额外判空。
// ============================================================================

use std::collections::VecDeque;
struct StockSpanner {
    stk: VecDeque<(i32, i32)>,
}

/**
 * `&self` means the method takes an immutable reference.
 * If you need a mutable reference, change it to `&mut self` instead.
 */
impl StockSpanner {
    fn new() -> Self {
        Self {
            // 栈底预置哨兵 (i32::MAX, -1)，避免循环中判空
            stk: vec![(i32::MAX, -1)].into_iter().collect(),
        }
    }

    fn next(&mut self, price: i32) -> i32 {
        // 当日自身计为 1 天跨度
        let mut cnt = 1;
        // 弹出栈顶所有价格不超过当日的元素并合并跨度
        while self.stk.back().unwrap().0 <= price {
            cnt += self.stk.pop_back().unwrap().1;
        }
        // 将当前价格及其总跨度压入单调栈
        self.stk.push_back((price, cnt));
        cnt
    }
}
