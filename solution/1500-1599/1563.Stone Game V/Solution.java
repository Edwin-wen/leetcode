// clang-format off
// ============================================================================
// 1563. 石子游戏 V - 方法一：记忆化搜索 + 剪枝
// 【算法思路】
// 1. 预处理前缀和数组 s，定义 dfs(i, j) 表示区间 [i, j] 上 Alice 能获得的最大分数。
// 2. 枚举切分点 k 将区间分为 [i, k]（和为 l）与 [k+1, j]（和为 r），Bob 保留较小的一侧；相等时两侧均可选择。
// 3. 剪枝优化：一侧得分上限不会超过其元素和的 2 倍。若 l < r 且 ans >= 2*l 则跳过；若 l > r 且 ans >= 2*r，因后续 r 只会更小，可直接 break。
// 【图示推演】
// 以 stoneValue = [6, 2, 3, 4, 5, 5] 为例：
//   dfs(0,5)：在 k=2 处切分为 [6,2,3](l=11) 和 [4,5,5](r=14)，保留左侧得 11 + dfs(0,2)
//   dfs(0,2)：在 k=0 处切分为 [6](l=6) 和 [2,3](r=5)，保留右侧得 5 + dfs(1,2)
//   dfs(1,2)：切分为 [2](l=2) 和 [3](r=3)，保留左侧得 2 + dfs(1,1) = 2
//   合计最大得分：11 + 5 + 2 = 18
// 【复杂度分析】
// 时间复杂度：O(n^3)，空间复杂度：O(n^2)，其中 n 为石子数量。
// ============================================================================
// clang-format on

class Solution {
    private int n;
    private int[] s;
    private int[] nums;
    private Integer[][] f;

    public int stoneGameV(int[] stoneValue) {
        n = stoneValue.length;
        s = new int[n + 1];
        nums = stoneValue;
        f = new Integer[n][n];
        for (int i = 1; i <= n; ++i) {
            s[i] = s[i - 1] + nums[i - 1];
        }
        return dfs(0, n - 1);
    }

    private int dfs(int i, int j) {
        if (i >= j) {
            return 0;
        }
        // 命中记忆化数组直接返回
        if (f[i][j] != null) {
            return f[i][j];
        }
        int ans = 0, l = 0, r = s[j + 1] - s[i];
        for (int k = i; k < j; ++k) {
            l += nums[k];
            r -= nums[k];
            if (l < r) {
                // 剪枝：左段最大总得分不超过 2*l，跳过
                if (ans > l * 2) {
                    continue;
                }
                ans = Math.max(ans, l + dfs(i, k));
            } else if (l > r) {
                // 剪枝：右段持续变小且上限不超过 2*r，直接 break
                if (ans > r * 2) {
                    break;
                }
                ans = Math.max(ans, r + dfs(k + 1, j));
            } else {
                ans = Math.max(ans, Math.max(l + dfs(i, k), r + dfs(k + 1, j)));
            }
        }
        return f[i][j] = ans;
    }
}
