// clang-format off
// ============================================================================
// 4113. 整除和博弈 - 方法一：记忆化搜索
//
// 【算法思路】
// 后缀中所有元素最终都会被取走，双方总分固定，因此最大化自己得分等价于最大化「当前玩家得分 - 对手得分」。定义 dfs(i) 为轮到当前玩家时，在后缀 nums[i..n-1] 上能取得的最大分差。
// 当前玩家可取 1 个元素 x = nums[i]，或（当 i + 1 < n 时）取 2 个元素和 s = nums[i] + nums[i+1]。若所取之和能被 3 整除，则换由对手行动，分差为 sum - dfs(next)；否则继续由自己行动，分差为 sum + dfs(next)。取两种选择的较大值并记忆化。
//
// 【图示推演】
// 以 nums = [3, 6, 4] 为例：
//   dfs(3) = 0
//   dfs(2): 取 4 (4%3!=0) -> 4 + dfs(3) = 4
//   dfs(1): 取 6 (6%3==0) -> 6 - dfs(2) = 2；取 6+4=10 (10%3!=0) -> 10 + dfs(3) = 10 -> 取 10
//   dfs(0): 取 3 (3%3==0) -> 3 - dfs(1) = -7；取 3+6=9 (9%3==0) -> 9 - dfs(2) = 5 -> 取 5
//   最终答案 dfs(0) = 5
//
// 【复杂度分析】
// 时间复杂度：O(n)，共有 n 个状态，每个状态转移为 O(1)。
// 空间复杂度：O(n)，记忆化数组与递归栈空间均为 O(n)。
// ============================================================================
// clang-format on

class Solution {
    private int[] nums;
    private Long[] memo;

    public long maxDifference(int[] nums) {
        this.nums = nums;
        // memo[i] 缓存从下标 i 开始的后缀上当前玩家能取得的最大分差
        this.memo = new Long[nums.length];
        return dfs(0);
    }

    private long dfs(int i) {
        if (i >= nums.length) {
            return 0;
        }
        if (memo[i] != null) {
            return memo[i];
        }
        int x = nums[i];
        // 取 1 个元素：和能被 3 整除则换对手（减去后续分差），否则自己继续（加上后续分差）
        long res = x % 3 == 0 ? x - dfs(i + 1) : x + dfs(i + 1);
        if (i + 1 < nums.length) {
            long s = x + nums[i + 1];
            // 取 2 个元素：同样依据和是否能被 3 整除决定后续分差符号，并取较大值
            long t = s % 3 == 0 ? s - dfs(i + 2) : s + dfs(i + 2);
            res = Math.max(res, t);
        }
        memo[i] = res;
        return res;
    }
}