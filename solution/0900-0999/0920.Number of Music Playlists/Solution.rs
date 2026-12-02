// ============================================================================
// 920. 播放列表的数量 - 方法一：动态规划
//
// 【算法思路】
// 1. 定义 f[i][j] 表示长度为 i 的播放列表中，恰好包含 j 首不同歌曲的合法方案数，初始 f[0][0] = 1，答案为 f[goal][n]。
// 2. 第 i 首歌有两种选择：① 播放一首新歌（此前未播放过），有 n - (j - 1) = n - j + 1 种选法，从 f[i-1][j-1] 转移；
// 3. ② 播放一首老歌（此前已播放过），因最近播放的 k 首歌不能重复，故仅当 j > k 时有 j - k 种选法，从 f[i-1][j] 转移。
//
// 【图示推演】
// 以 n = 2, goal = 3, k = 1 为例：
//   i=1: f[1][1] = f[0][0] * 2 = 2
//   i=2: f[2][1] = 0 (j<=k 不能播老歌); f[2][2] = f[1][1] * 1 = 2
//   i=3: f[3][2] = f[2][1]*1 + f[2][2]*(2-1) = 0 + 2 = 2 -> 返回 2。
//
// 【复杂度分析】
// - 时间复杂度：O(goal * n)，两层循环填表。
// - 空间复杂度：O(goal * n)，二维 DP 表大小。
// ============================================================================

impl Solution {
    #[allow(dead_code)]
    pub fn num_music_playlists(n: i32, goal: i32, k: i32) -> i32 {
        let mut dp: Vec<Vec<i64>> = vec![vec![0; n as usize + 1]; goal as usize + 1];

        // Initialize the dp vector
        dp[0][0] = 1;

        // Begin the dp process
        for i in 1..=goal as usize {
            for j in 1..=n as usize {
                // Choose the song that has not been chosen before
                // We have n - (j - 1) songs to choose
                // 第 i 首选新歌：从剩余 n - j + 1 首未听过的歌中选择
                dp[i][j] += dp[i - 1][j - 1] * ((n - ((j as i32) - 1)) as i64);

                // Choose the song that has been chosen before
                // We have j - k songs to choose if j > k
                if (j as i32) > k {
                    // 第 i 首选老歌：当 j > k 时有 j - k 种选法
                    dp[i][j] += dp[i - 1][j] * (((j as i32) - k) as i64);
                }

                // Update dp[i][j]
                // 对 10^9 + 7 取模
                dp[i][j] %= ((1e9 as i32) + 7) as i64;
            }
        }

        dp[goal as usize][n as usize] as i32
    }
}
