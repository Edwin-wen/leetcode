// clang-format off
// ============================================================================
// 975. 奇偶跳 - 方法二：有序集合 + 动态规划
//
// 【算法思路】
// 与方法一相同，先从右向左利用有序映射 O(n log n) 预处理出每个位置奇跳和偶跳的下一步下标 g[i][1] 和 g[i][0]。
// 由于所有合法跳跃严格向右（g[i][k] > i 或等于 -1），状态转移构成天然的有向无环图，因此可直接采用自底向上动态规划，避免长链数据下的深层递归栈开销。
// 令 f[i][k] 表示从 i 出发下一步奇偶性为 k 能否到达终点，初始 f[n-1][0] = f[n-1][1] = true，倒序递推 f[i][k] = f[g[i][k]][k ^ 1]，最后统计 f[i][1] 为真的个数。
//
// 【图示推演】
// 以 arr = [10, 13, 12, 14, 15] 为例（已知 g[3][1]=4, g[2][1]=3, g[1][1]=3, g[0][1]=2）：
//   初始化：f[4][0]=T, f[4][1]=T
//   i=3：f[3][1] = f[4][0] = T, f[3][0] = F
//   i=2：f[2][1] = f[3][0] = F, f[2][0] = F
//   i=1：f[1][1] = f[3][0] = F, f[1][0] = f[2][1] = F
//   i=0：f[0][1] = f[2][0] = F, f[0][0] = F
//   统计 f[i][1] 为真者：i=3, 4，共 2 个。
//
// 【复杂度分析】
// 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为数组长度。
// ============================================================================
// clang-format on

class Solution {
    public int oddEvenJumps(int[] arr) {
        TreeMap<Integer, Integer> tm = new TreeMap<>();
        int n = arr.length;
        int[][] g = new int[n][2];
        for (int i = n - 1; i >= 0; --i) {
            // TreeMap.ceilingEntry 求奇跳目标，同值时后覆盖先从而保持最小下标
            var hi = tm.ceilingEntry(arr[i]);
            g[i][1] = hi == null ? -1 : hi.getValue();
            // TreeMap.floorEntry 求右侧 <= arr[i] 的最大元素下标作为偶跳目标
            var lo = tm.floorEntry(arr[i]);
            g[i][0] = lo == null ? -1 : lo.getValue();
            tm.put(arr[i], i);
        }
        boolean[][] f = new boolean[n][2];
        // 终点处于任意奇偶状态均视为已到达
        f[n - 1][0] = f[n - 1][1] = true;
        for (int i = n - 2; i >= 0; --i) {
            for (int k = 0; k < 2; ++k) {
                int j = g[i][k];
                if (j != -1) {
                    // 倒序状态转移：若存在后继 j，则转移到相反奇偶状态 f[j][k^1]
                    f[i][k] = f[j][k ^ 1];
                }
            }
        }
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            // 统计满足 f[i][1] == true 的好起点个数
            if (f[i][1]) {
                ++ans;
            }
        }
        return ans;
    }
}
