// ============================================================================
// 1052. 爱生气的书店老板 - 方法一：定长滑动窗口
//
// 【算法思路】
// 老板不生气的分钟（grumpy[i] == 0）里的顾客一定会满意，可先直接累加为固定满意人数 tot。
// 秘密技巧能连续消除 minutes 分钟内的生气状态，因此只需在所有长度为 minutes 的窗口中，找出能挽回的最大生气顾客数 mx，答案即为 tot + mx。
//
// 【图示推演】
// customers = [1, 0, 1, 2, 1, 1, 7, 5], grumpy = [0, 1, 0, 1, 0, 1, 0, 1], minutes = 3
// 固定满意客流 tot = 1 + 1 + 1 + 7 = 10
// 生气客流序列:      [0, 0, 0, 2, 0, 1, 0, 5]
// 窗口 [0..2]: 0+0+0 = 0  -> mx = 0
// 窗口 [3..5]: 2+0+1 = 3  -> mx = 3
// 窗口 [5..7]: 1+0+5 = 6  -> mx = 6 (最优窗口在最后 3 分钟)
// 最终答案: tot + mx = 10 + 6 = 16
//
// 【复杂度分析】
// 时间复杂度：O(n)，仅需单次线性扫描；空间复杂度：O(1)。
// ============================================================================

impl Solution {
    pub fn max_satisfied(customers: Vec<i32>, grumpy: Vec<i32>, minutes: i32) -> i32 {
        let mut cnt = 0;
        let mut tot = 0;
        let minutes = minutes as usize;
        for i in 0..minutes {
            // 累加初始窗口内老板生气时的顾客数
            cnt += customers[i] * grumpy[i];
            // 使用 1 - grumpy[i] 提取不生气分钟的固定满意客流
            tot += customers[i] * (1 - grumpy[i]);
        }
        let mut mx = cnt;
        let n = customers.len();
        for i in minutes..n {
            cnt += customers[i] * grumpy[i];
            // 窗口滑动一步，踢出左边界元素的生气客流贡献
            cnt -= customers[i - minutes] * grumpy[i - minutes];
            mx = mx.max(cnt);
            tot += customers[i] * (1 - grumpy[i]);
        }
        tot + mx
    }
}
