// ============================================================================
// 2212. 射箭比赛中的最大得分 - 方法一：二进制枚举
// 【题目描述】
// Alice 和 Bob 是一场射箭比赛中的对手。比赛规则如下：
//
// - Alice 先射 numArrows 支箭，然后 Bob 也射 numArrows 支箭。
//
// - 分数按下述规则计算：
//
// - 箭靶有若干整数计分区域，范围从 0 到 11 （含 0 和 11）。
//
// - 箭靶上每个区域都对应一个得分 k（范围是 0 到 11），Alice 和 Bob 分别在得分 k 区域射中 a_k 和 b_k 支箭。如果 a_k >= b_k ，那么 Alice 得 k 分。如果 a_k < b_k ，则 Bob 得 k 分
//
// - 如果 a_k == b_k == 0 ，那么无人得到 k 分。
//
// -
//
// 例如，Alice 和 Bob 都向计分为 11 的区域射 2 支箭，那么 Alice 得 11 分。如果 Alice 向计分为 11 的区域射 0 支箭，但 Bob 向同一个区域射 2 支箭，那么 Bob 得 11 分。
//
// 给你整数 numArrows 和一个长度为 12 的整数数组 aliceArrows ，该数组表示 Alice 射中 0 到 11 每个计分区域的箭数量。现在，Bob 想要尽可能 最大化 他所能获得的总分。
//
// 返回数组 bobArrows ，该数组表示 Bob 射中 0 到 11 每个 计分区域的箭数量。且 bobArrows 的总和应当等于 numArrows 。
//
// 如果存在多种方法都可以使 Bob 获得最大总分，返回其中 任意一种 即可。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：numArrows = 9, aliceArrows = [1,1,0,1,0,0,2,1,0,1,2,0]
// 输出：[0,0,0,0,1,1,0,0,1,2,3,1]
// 解释：上表显示了比赛得分情况。
// Bob 获得总分 4 + 5 + 8 + 9 + 10 + 11 = 47 。
// 可以证明 Bob 无法获得比 47 更高的分数。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：numArrows = 3, aliceArrows = [0,0,1,0,0,0,0,0,0,0,0,2]
// 输出：[0,0,0,0,0,0,0,0,1,1,1,0]
// 解释：上表显示了比赛得分情况。
// Bob 获得总分 8 + 9 + 10 = 27 。
// 可以证明 Bob 无法获得比 27 更高的分数。
//
// 提示：
//
// - 1 <= numArrows <= 10^5
//
// - aliceArrows.length == bobArrows.length == 12
//
// - 0 <= aliceArrows[i], bobArrows[i] <= numArrows
//
// - sum(aliceArrows[i]) == numArrows
//
// 【算法思路】
// 计分区域只有 m = 12 个（0 到 11 环）。Bob 要赢下第 i 环，最少只需射出 aliceArrows[i] + 1 支箭即可获得 i 分，多射没有额外收益。
// 用 12 位二进制掩码 mask 枚举 Bob 赢下的区域子集（共 2^12 = 4096 种）：累加该子集所需的总箭数 cnt 与总得分 s，若 cnt <= numArrows 且 s > mx 则更新最优掩码 st。最后按 st 还原各环箭数，并将剩余未用完的箭全部放入 0 环即可。
// 【图示推演】
// 以 numArrows = 9, aliceArrows = [1,1,0,1,0,0,2,1,0,1,2,0] 为例：
// 枚举 mask，当选中 {4, 5, 7, 8, 9, 11} 等子集时，计算所需箭数 cnt = sum(alice[i]+1)
// 在满足 cnt <= 9 的所有掩码中找到最大得分 s = 47 对应的最优掩码 st
// 按 st 分配 alice[i]+1 支箭，剩余箭数加到 ans[0]
// 【复杂度分析】
// 时间复杂度：O(m * 2^m)，其中 m = 12，总计算量约 12 * 4096。
// 空间复杂度：O(1)（不计返回结果数组空间）。
// ============================================================================

impl Solution {
    pub fn maximum_bob_points(num_arrows: i32, alice_arrows: Vec<i32>) -> Vec<i32> {
        let mut st = 0;
        let mut mx = 0;
        let m = alice_arrows.len();
        // 二进制枚举 12 个区域的所有得分组合
        for mask in 1..(1 << m) {
            let mut cnt = 0;
            let mut s = 0;
            for i in 0..m {
                if (mask >> i) & 1 == 1 {
                    s += i as i32;
                    // 赢下第 i 环最少消耗 alice_arrows[i] + 1 支箭
                    cnt += alice_arrows[i] + 1;
                }
            }
            if cnt <= num_arrows && s > mx {
                mx = s;
                st = mask;
            }
        }
        let mut ans = vec![0; m];
        let mut num_arrows = num_arrows;
        for i in 0..m {
            if (st >> i) & 1 == 1 {
                ans[i] = alice_arrows[i] + 1;
                num_arrows -= ans[i];
            }
        }
        // 将多余的箭全部放入 0 环
        ans[0] += num_arrows;
        ans
    }
}
