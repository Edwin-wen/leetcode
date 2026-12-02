// ============================================================================
// 2412. 完成所有交易的初始最少钱数 - 方法一：贪心
// 【算法思路】
// 要求在任意顺序下都能完成所有交易，最坏情况必然是先执行所有亏钱交易（cost > cashback），再执行某笔关键交易。设所有亏钱交易的净亏损总和为 s = sum(max(0, cost - cashback))。
// 枚举每一笔交易 [a, b] 作为资金跌至最低点时的那笔交易：若该笔本身亏钱（a > b），则其净亏损 a - b 已计入 s，此前亏损为 s - (a - b)，加上本笔花费 a 共需 s + b；若该笔不亏钱（a <= b），此前最多亏损 s，加上本笔花费 a 共需 s + a。取所有交易的最大值即为答案。
// 【图示推演】
// 以 transactions = [[2,1], [5,0], [4,2]] 为例：
//   所有交易均亏钱，总净亏损 s = (2-1) + (5-0) + (4-2) = 1 + 5 + 2 = 8
//   枚举每笔作为最低点触发交易：
//     [2,1] (亏): s + 1 = 9
//     [5,0] (亏): s + 0 = 8
//     [4,2] (亏): s + 2 = 10  => 最大值为 10
// 【复杂度分析】
// 时间复杂度：O(n)，两次线性遍历交易数组。
// 空间复杂度：O(1)，仅使用常数级辅助变量。
// ============================================================================

impl Solution {
    pub fn minimum_money(transactions: Vec<Vec<i32>>) -> i64 {
        let mut s: i64 = 0;
        for transaction in &transactions {
            let (a, b) = (transaction[0], transaction[1]);
            // 累加所有亏钱交易的总净亏损 s
            s += (a - b).max(0) as i64;
        }
        let mut ans = 0;
        for transaction in &transactions {
            let (a, b) = (transaction[0], transaction[1]);
            if a > b {
                // 亏钱交易触发最低点需 s + cashback
                ans = ans.max(s + b as i64);
            } else {
                // 非亏钱交易触发最低点需 s + cost
                ans = ans.max(s + a as i64);
            }
        }
        ans
    }
}
