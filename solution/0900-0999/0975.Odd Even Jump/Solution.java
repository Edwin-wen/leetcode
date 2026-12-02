// clang-format off
// ============================================================================
// 975. 奇偶跳 - 方法一：有序集合 + 记忆化搜索
//
// 【算法思路】
// 奇数跳需去右侧不小于 arr[i] 的最小值（同值取最小下标），偶数跳需去右侧不大于 arr[i] 的最大值（同值取最小下标）。
// 从右往左扫描数组，用有序映射（key=元素值，val=最新覆盖的最小下标）即可 O(log n) 查得每个位置的后继 g[i][1]（奇跳）和 g[i][0]（偶跳），无后继记为 -1。
// 接着以 dfs(i, k) 记忆化搜索从下标 i、下一步奇偶性为 k 出发能否到达终点 n-1，统计所有 dfs(i, 1) 为真的起点个数。
//
// 【图示推演】
// 以 arr = [10, 13, 12, 14, 15] 为例，从右往左构建有序表并求 g：
//   i=4 (15): d={15:4}
//   i=3 (14): g[3][1]=4(>=14最小), g[3][0]=-1; d={14:3, 15:4}
//   i=2 (12): g[2][1]=3(>=12最小), g[2][0]=-1; d={12:2, 14:3, 15:4}
//   i=1 (13): g[1][1]=3(>=13最小), g[1][0]=2(<=13最大); d={12:2, 13:1, 14:3, 15:4}
//   i=0 (10): g[0][1]=2(>=10最小), g[0][0]=-1
//   搜索起点奇跳：i=3->4(达), i=4(达)；其余均卡死，共 2 个好起点。
//
// 【复杂度分析】
// 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为数组长度。
// ============================================================================
// clang-format on

class Solution {
    private int n;
    private Integer[][] f;
    private int[][] g;

    public int oddEvenJumps(int[] arr) {
        TreeMap<Integer, Integer> tm = new TreeMap<>();
        n = arr.length;
        f = new Integer[n][2];
        g = new int[n][2];
        for (int i = n - 1; i >= 0; --i) {
            // ceilingEntry 查找右侧不小于 arr[i] 的最小键值作为奇数跳目标
            var hi = tm.ceilingEntry(arr[i]);
            g[i][1] = hi == null ? -1 : hi.getValue();
            // floorEntry 查找右侧不大于 arr[i] 的最大键值作为偶数跳目标
            var lo = tm.floorEntry(arr[i]);
            g[i][0] = lo == null ? -1 : lo.getValue();
            tm.put(arr[i], i);
        }
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            // 累加每个索引作为起点（第 1 步为奇数跳）的可达性
            ans += dfs(i, 1);
        }
        return ans;
    }

    private int dfs(int i, int k) {
        if (i == n - 1) {
            return 1;
        }
        if (g[i][k] == -1) {
            return 0;
        }
        if (f[i][k] != null) {
            return f[i][k];
        }
        // 沿后继下标转移并翻转奇偶标记，用 Integer[][] 区分未访问(null)与结果(0/1)
        return f[i][k] = dfs(g[i][k], k ^ 1);
    }
}
