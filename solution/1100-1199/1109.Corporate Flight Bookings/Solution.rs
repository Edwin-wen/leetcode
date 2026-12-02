// ============================================================================
// 1109. 航班预订统计 - 方法一：差分数组
// 【算法思路】
// 每条预订记录 [first, last, seats] 等价于对闭区间 [first-1, last-1] 内的所有航班统一增加 seats 个座位。
// 使用差分数组 ans：在区间起点 first-1 处加上 seats，在区间终点后一位 last（若 last < n）处减去 seats，将区间更新降为 O(1) 的两次单点修改。
// 处理完所有预订后，对差分数组从左到右求前缀和，即可还原每个航班最终预订的座位总数。
// 【图示推演】
// 示例：bookings = [[1,2,10],[2,3,20],[2,5,25]], n = 5
// 初始差分 ans = [ 0,   0,   0,  0,  0]
// [1,2,10]  -> [10,   0, -10,  0,  0]  (ans[0]+=10, ans[2]-=10)
// [2,3,20]  -> [10,  20, -10,-20,  0]  (ans[1]+=20, ans[3]-=20)
// [2,5,25]  -> [10,  45, -10,-20,  0]  (ans[1]+=25, last=5 不越界忽略)
// 前缀和还原 -> [10,  55,  45, 25, 25]
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n 为航班数，m 为预订记录数。
// 空间复杂度：O(1)（不计返回结果数组 ans）。
// ============================================================================

impl Solution {
    #[allow(dead_code)]
    pub fn corp_flight_bookings(bookings: Vec<Vec<i32>>, n: i32) -> Vec<i32> {
        let mut ans = vec![0; n as usize];

        // Build the difference vector first
        for b in &bookings {
            let (l, r) = ((b[0] as usize) - 1, (b[1] as usize) - 1);
            // 差分数组左端点 l 增加预订座位数
            ans[l] += b[2];
            if r < (n as usize) - 1 {
                // 若右端点未达末尾，在 r+1 处减去座位数
                ans[r + 1] -= b[2];
            }
        }

        // Build the prefix sum vector based on the difference vector
        for i in 1..n as usize {
            // 对差分数组求前缀和，还原各航班座位数
            ans[i] += ans[i - 1];
        }

        ans
    }
}
