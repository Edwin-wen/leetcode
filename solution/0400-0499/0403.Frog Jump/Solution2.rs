// ============================================================================
// 403. 青蛙过河 - 方法二：动态规划
//
// 【算法思路】
// 定义状态 f[i][k] 表示能否以最后一步跳跃距离 k 到达第 i 块石子，初始状态 f[0][0] = true。
// 枚举当前石子 i，倒序枚举上一块石子 j（j 从 i - 1 到 0），两者间距 k = stones[i] - stones[j]。
// 由于从第 0 块到第 j 块石子最多跳 j 步、最大步长不超过 j + 1，因此若 k - 1 > j 说明更靠左的石子距离更远无法一次跳达，可直接 break 剪枝；否则 f[i][k] = f[j][k-1] || f[j][k] || f[j][k+1]。
//
// 【图示推演】
// 状态转移示意（i 在 j 右侧，k = stones[i] - stones[j]）：
//   j 号石子 (前一步长 k-1, k, k+1)  ===跳 k 步===>  i 号石子 (f[i][k])
//   剪枝条件：到达 j 时步长至多为 j，故从 j 出发至多跳 j + 1；
//   当 k > j + 1（即 k - 1 > j）且 j 递减时，后续 k 更大，直接终止内层循环。
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，两层循环枚举石子对 (i, j)，每对仅 O(1) 转移。
// 空间复杂度：O(n^2)，二维布尔数组 f 占用 O(n^2) 空间。
// ============================================================================

impl Solution {
    #[allow(dead_code)]
    pub fn can_cross(stones: Vec<i32>) -> bool {
        let n = stones.len();
        let mut dp = vec![vec![false; n]; n];

        // Initialize the dp vector
        dp[0][0] = true;

        // Begin the actual dp process
        // 外层按顺序枚举目标石子 i
        for i in 1..n {
            // 内层倒序枚举前驱石子 j，间距 k 单调增大
            for j in (0..=i - 1).rev() {
                let k = (stones[i] - stones[j]) as usize;
                // 若 k - 1 > j 则步长超出可达上界，提前结束内层循环
                if k - 1 > j {
                    break;
                }
                // 根据上一步距 k-1、k、k+1 的可达性更新 dp[i][k]
                dp[i][k] = dp[j][k - 1] || dp[j][k] || dp[j][k + 1];
                if i == n - 1 && dp[i][k] {
                    return true;
                }
            }
        }

        false
    }
}
