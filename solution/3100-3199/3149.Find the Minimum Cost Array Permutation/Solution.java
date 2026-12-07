// clang-format off
// ============================================================================
// 3149. 找出分数最低的排列 - 方法一：状态压缩 + 记忆化搜索
//
// 【算法思路】
// 排列的分数由相邻项 |perm[i] - nums[perm[i+1]]| 及首尾闭合项组成，循环移位不改变总分数。
// 由于要求返回字典序最小的排列，首位必然固定为 0；其余位置用二进制状态 mask 表示已选数字集合，pre 表示上一个数字。
// 定义 dfs(mask, pre) 为当前状态下补全剩余位置的最小代价，再通过 g(mask, pre) 按字典序从小到大回溯构造最优排列。
//
// 【图示推演】
// 以 nums = [1, 0, 2] 为例（固定 perm[0] = 0，初始 mask = 001₂, pre = 0）：
//   dfs(001₂, 0):
//     ├─ 选 cur=1: |0 - nums[1]| + dfs(011₂, 1) = |0-0| + |1-nums[2]| + |2-nums[0]| = 0 + 1 + 1 = 2
//     └─ 选 cur=2: |0 - nums[2]| + dfs(101₂, 2) = |0-2| + |2-nums[1]| + |1-nums[0]| = 2 + 2 + 0 = 4
//   最优值为 2，g(001₂, 0) 优先选择 cur=1 -> cur=2，构造出字典序最小排列 [0, 1, 2]。
//
// 【复杂度分析】
// 时间复杂度：O(n^2 * 2^n)，状态数为 O(n * 2^n)，每个状态枚举 O(n) 个转移。
// 空间复杂度：O(n * 2^n)，用于存储记忆化数组与递归栈。
// ============================================================================
// clang-format on

class Solution {
    private Integer[][] f;
    private int[] nums;
    private int[] ans;
    private int n;

    public int[] findPermutation(int[] nums) {
        n = nums.length;
        ans = new int[n];
        this.nums = nums;
        f = new Integer[1 << n][n];
        g(1, 0, 0);
        return ans;
    }

    private int dfs(int mask, int pre) {
        // 所有数字均已选取，返回最后一个元素回到 0 的闭合边代价
        if (mask == (1 << n) - 1) {
            return Math.abs(pre - nums[0]);
        }
        if (f[mask][pre] != null) {
            return f[mask][pre];
        }
        int res = Integer.MAX_VALUE;
        for (int cur = 1; cur < n; ++cur) {
            // 枚举未在 mask 中出现的数字 cur 进行状态转移
            if ((mask >> cur & 1) == 0) {
                res = Math.min(res, Math.abs(pre - nums[cur]) + dfs(mask | 1 << cur, cur));
            }
        }
        return f[mask][pre] = res;
    }

    private void g(int mask, int pre, int k) {
        ans[k] = pre;
        if (mask == (1 << n) - 1) {
            return;
        }
        int res = dfs(mask, pre);
        for (int cur = 1; cur < n; ++cur) {
            if ((mask >> cur & 1) == 0) {
                // 从小到大寻找满足最优解的 cur，确保构造出的排列字典序最小
                if (Math.abs(pre - nums[cur]) + dfs(mask | 1 << cur, cur) == res) {
                    g(mask | 1 << cur, cur, k + 1);
                    break;
                }
            }
        }
    }
}