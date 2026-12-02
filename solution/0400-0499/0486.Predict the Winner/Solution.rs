// ============================================================================
// 486. 预测赢家 - 方法一：记忆化搜索
//
// 【算法思路】
// 定义 dfs(i, j) 为在子数组 nums[i..j] 上当前先手玩家相对于另一名玩家所能获得的最大净胜分差。
// 边界 i > j 时分差为 0；否则先手可选左端得 nums[i] - dfs(i+1, j) 或选右端得 nums[j] - dfs(i, j-1)，取二者较大值并记忆化缓存，最终判断 dfs(0, n-1) >= 0。
//
// 【图示推演】
// 以 nums = [1, 5, 2] 为例：
// dfs(0, 2) = max(1 - dfs(1, 2), 2 - dfs(0, 1))
// 其中 dfs(1, 2) = max(5-2, 2-5) = 3，dfs(0, 1) = max(1-5, 5-1) = 4
// 故 dfs(0, 2) = max(1 - 3, 2 - 4) = -2 < 0 -> 先手必败返回 false
//
// 【复杂度分析】
// 时间复杂度 O(n^2)，空间复杂度 O(n^2)。
//
// 【语言实现说明】
// Rust 实现以 i == j 为递归基直接返回 nums[i]，避免 usize 下标执行 j - 1 时下溢。
// ============================================================================

impl Solution {
    pub fn predict_the_winner(nums: Vec<i32>) -> bool {
        let n = nums.len();
        let mut f = vec![vec![0; n]; n];
        Self::dfs(&nums, &mut f, 0, n - 1) >= 0
    }

    fn dfs(nums: &Vec<i32>, f: &mut Vec<Vec<i32>>, i: usize, j: usize) -> i32 {
        // 仅剩单个元素时必拿该元素，同时避免 j=0 时减一发生无符号下溢
        if i == j {
            return nums[i] as i32;
        }
        // 若 f[i][j] 已计算过则直接返回缓存结果
        if f[i][j] != 0 {
            return f[i][j];
        }
        // 比较取左端与取右端两种决策下的最大净胜分差
        f[i][j] = std::cmp::max(
            nums[i] - Self::dfs(nums, f, i + 1, j),
            nums[j] - Self::dfs(nums, f, i, j - 1),
        );
        f[i][j]
    }
}
