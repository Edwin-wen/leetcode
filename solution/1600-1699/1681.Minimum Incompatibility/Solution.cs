// ============================================================================
// 1681. 最小不兼容性 - 方法一：预处理 + 状态压缩 + 动态规划
//
// 【算法思路】
// 每个子集大小固定为 m = n / k，n <= 16 适合状态压缩 DP。
// 先预处理所有恰好包含 m 个元素且元素互不相同的子集掩码 i，记录其不兼容性 g[i] = max - min。
// 设 f[i] 表示已划分元素集合为 i 时的最小不兼容性和；枚举未选且值互不重复的候选集合 mask，遍历其子集 j 若 g[j] 有效则转移 f[i | j] = min(f[i | j], f[i] + g[j])。
//
// 【图示推演】
// 以 nums = [1, 2, 1, 4], k = 2 (m = 2) 为例：
//   合法子集 g：0011(1,2)->1, 1001(1,4)->3, 0110(2,1)->1, 1100(1,4)->3, 1010(2,4)->2
//   f[0000] = 0 -> 枚举子集转移得 f[0011]=1, f[1001]=3 等
//   由 f[0011]=1 加上补集 1100(g=3) -> f[1111] = min(..., 1+3) = 4
//
// 【复杂度分析】
// 时间复杂度：O(3^n)，枚举状态及其补集的子集总计 O(3^n)。
// 空间复杂度：O(2^n)，状态数组 f 与预处理数组 g 均为 2^n。
// ============================================================================

public class Solution {
    public int MinimumIncompatibility(int[] nums, int k) {
        int n = nums.Length;
        int m = n / k;
        int[] g = new int[1 << n];
        Array.Fill(g, -1);
        for (int i = 1; i < 1 << n; ++i) {
            // 仅预处理元素个数为 m 且无重复值的子集
            if (bitCount(i) != m) {
                continue;
            }
            HashSet<int> s = new();
            int mi = 20, mx = 0;
            for (int j = 0; j < n; ++j) {
                if ((i >> j & 1) == 1) {
                    if (s.Contains(nums[j])) {
                        break;
                    }
                    s.Add(nums[j]);
                    mi = Math.Min(mi, nums[j]);
                    mx = Math.Max(mx, nums[j]);
                }
            }
            if (s.Count == m) {
                // 记录合法子集的不兼容性
                g[i] = mx - mi;
            }
        }
        int[] f = new int[1 << n];
        int inf = 1 << 30;
        Array.Fill(f, inf);
        f[0] = 0;
        for (int i = 0; i < 1 << n; ++i) {
            if (f[i] == inf) {
                continue;
            }
            HashSet<int> s = new();
            int mask = 0;
            for (int j = 0; j < n; ++j) {
                // 筛选未选且值不重复的下标组成候选掩码 mask
                if ((i >> j & 1) == 0 && !s.Contains(nums[j])) {
                    s.Add(nums[j]);
                    mask |= 1 << j;
                }
            }
            if (s.Count < m) {
                continue;
            }
            // 枚举 mask 的子集 j 更新 f[i | j]
            for (int j = mask; j > 0; j = (j - 1) & mask) {
                if (g[j] != -1) {
                    f[i | j] = Math.Min(f[i | j], f[i] + g[j]);
                }
            }
        }
        return f[(1 << n) - 1] == inf ? -1 : f[(1 << n) - 1];
    }

    private int bitCount(int x) {
        int cnt = 0;
        while (x > 0) {
            x &= x - 1;
            ++cnt;
        }
        return cnt;
    }
}
