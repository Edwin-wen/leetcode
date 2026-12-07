// clang-format off
// ============================================================================
// 1563. 石子游戏 V - 方法一：记忆化搜索 + 剪枝
// 【题目描述】
// 几块石子 排成一行 ，每块石子都有一个关联值，关联值为整数，由数组 stoneValue 给出。
//
// 游戏中的每一轮：Alice 会将这行石子分成两个 非空行（即，左侧行和右侧行）；Bob 负责计算每一行的值，即此行中所有石子的值的总和。Bob 会丢弃值最大的行，Alice 的得分为剩下那行的值（每轮累加）。如果两行的值相等，Bob 让 Alice 决定丢弃哪一行。下一轮从剩下的那一行开始。
//
// 只 剩下一块石子 时，游戏结束。Alice 的分数最初为 0 。
//
// 返回 Alice 能够获得的最大分数 。
//
// 示例 1：
//
// 输入：stoneValue = [6,2,3,4,5,5]
// 输出：18
// 解释：在第一轮中，Alice 将行划分为 [6，2，3]，[4，5，5] 。左行的值是 11 ，右行的值是 14 。Bob 丢弃了右行，Alice 的分数现在是 11 。
// 在第二轮中，Alice 将行分成 [6]，[2，3] 。这一次 Bob 扔掉了左行，Alice 的分数变成了 16（11 + 5）。
// 最后一轮 Alice 只能将行分成 [2]，[3] 。Bob 扔掉右行，Alice 的分数现在是 18（16 + 2）。游戏结束，因为这行只剩下一块石头了。
//
// 示例 2：
//
// 输入：stoneValue = [7,7,7,7,7,7,7]
// 输出：28
//
// 示例 3：
//
// 输入：stoneValue = [4]
// 输出：0
//
// 提示：
//
// - 1 <= stoneValue.length <= 500
//
// - 1 <= stoneValue[i] <= 10^6
//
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
public:
    int stoneGameV(vector<int>& stoneValue) {
        int n = stoneValue.size();
        int s[n + 1];
        s[0] = 0;
        for (int i = 0; i < n; i++) {
            s[i + 1] = s[i] + stoneValue[i];
        }
        int f[n][n];
        memset(f, -1, sizeof(f));
        auto dfs = [&](this auto&& dfs, int i, int j) -> int {
            if (i >= j) {
                return 0;
            }
            // 命中记忆化缓存直接返回
            if (f[i][j] != -1) {
                return f[i][j];
            }
            int ans = 0, l = 0, r = s[j + 1] - s[i];
            for (int k = i; k < j; ++k) {
                l += stoneValue[k];
                r -= stoneValue[k];
                if (l < r) {
                    // 剪枝：左段最大可能总得分不超过 2*l，若已不如 ans 则跳过
                    if (ans > l * 2) {
                        continue;
                    }
                    ans = max(ans, l + dfs(i, k));
                } else if (l > r) {
                    // 剪枝：右段随 k 增大而减小，若 2*r 不如 ans 则后续均无更优解，直接退出
                    if (ans > r * 2) {
                        break;
                    }
                    ans = max(ans, r + dfs(k + 1, j));
                } else {
                    ans = max({ans, l + dfs(i, k), r + dfs(k + 1, j)});
                }
            }
            return f[i][j] = ans;
        };
        return dfs(0, n - 1);
    }
};
