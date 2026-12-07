// ============================================================================
// 2770. 达到末尾下标所需的最大跳跃次数 - 方法一：记忆化搜索
// 【算法思路】
// 1. 定义 dfs(i) 表示从下标 i 跳到末尾下标 n - 1 的最大跳跃次数，到达终点时返回 0。
// 2. 枚举所有 j > i，若 |nums[i] - nums[j]| <= target，则用 1 + dfs(j) 更新最大跳数；若无合法落点则返回负无穷。
// 3. 使用记忆化数组 f 缓存每个下标的结果，最终若 dfs(0) < 0 则返回 -1。
// 【图示推演】
// 例: nums = [1, 3, 6, 4, 1, 2], target = 2
// 合法路径: 0(1) -> 1(3) -> 3(4) -> 5(2) (共 3 步)
// dfs(5)=0, dfs(3)=1, dfs(1)=2, dfs(0)=3 -> 返回 3
// 【复杂度分析】
// 时间复杂度：O(n^2)；空间复杂度：O(n)，其中 n 为数组长度。
// ============================================================================

impl Solution {
    pub fn maximum_jumps(nums: Vec<i32>, target: i32) -> i32 {
        let n = nums.len();
        let mut f = vec![-1; n];

        fn dfs(i: usize, nums: &Vec<i32>, target: i32, f: &mut Vec<i32>) -> i32 {
            if i == nums.len() - 1 {
                return 0;
            }
            // 记忆化命中，直接返回已计算的最大跳跃次数
            if f[i] != -1 {
                return f[i];
            }
            f[i] = -(1 << 30);
            for j in i + 1..nums.len() {
                // 枚举所有满足差值不超过 target 的落点 j 进行状态转移
                if (nums[i] - nums[j]).abs() <= target {
                    f[i] = f[i].max(1 + dfs(j, nums, target, f));
                }
            }
            f[i]
        }

        let ans = dfs(0, &nums, target, &mut f);
        // 若结果为负说明无法到达末尾下标，返回 -1
        if ans < 0 {
            -1
        } else {
            ans
        }
    }
}
