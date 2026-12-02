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

function stoneGameV(stoneValue: number[]): number {
    const n = stoneValue.length;
    const s: number[] = Array(n + 1).fill(0);
    for (let i = 0; i < n; i++) {
        s[i + 1] = s[i] + stoneValue[i];
    }
    const f: number[][] = Array.from({ length: n }, () => Array(n).fill(-1));

    const dfs = (i: number, j: number): number => {
        if (i >= j) {
            return 0;
        }
        // 命中记忆化表直接返回
        if (f[i][j] !== -1) {
            return f[i][j];
        }
        let [ans, l, r] = [0, 0, s[j + 1] - s[i]];
        for (let k = i; k < j; ++k) {
            l += stoneValue[k];
            r -= stoneValue[k];
            if (l < r) {
                // 剪枝：左段上限不超过 2*l，跳过
                if (ans > l * 2) {
                    continue;
                }
                ans = Math.max(ans, l + dfs(i, k));
            } else if (l > r) {
                // 剪枝：右段递减且上限不超过 2*r，直接跳出循环
                if (ans > r * 2) {
                    break;
                }
                ans = Math.max(ans, r + dfs(k + 1, j));
            } else {
                ans = Math.max(ans, l + dfs(i, k), r + dfs(k + 1, j));
            }
        }
        return (f[i][j] = ans);
    };

    return dfs(0, n - 1);
}
