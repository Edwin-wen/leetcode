// clang-format off
// ============================================================================
// 1562. 查找大小为 M 的最新分组 - 方法一：并查集
// 【算法思路】
// 1. 若 m == n，最后一步整个串全为 1，直接返回 n。
// 2. 否则正向遍历 arr，用并查集维护已置为 1 的连续连通块及其大小 size。
// 3. 在将当前位置 v 与已置 1 的左邻 v-1 或右邻 v+1 合并前，若邻居所在块大小恰好为 m，则说明合并前的步骤 i（1-based 为第 i 步）存在长度为 m 的组，更新 ans = i。
// 【图示推演】
// 以 arr = [3, 5, 1, 2, 4], m = 1 为例（转为 0-based: [2, 4, 0, 1, 3]）：
//   i=0, v=2: 无已访问邻居 -> 块 {2}(size=1)
//   i=1, v=4: 无已访问邻居 -> 块 {4}(size=1)
//   i=2, v=0: 无已访问邻居 -> 块 {0}(size=1)
//   i=3, v=1: 左邻 0(size=1==m) -> ans=3，右邻 2(size=1==m) -> ans=3，合并为 {0,1,2}(size=3)
//   i=4, v=3: 左邻 2(size=3), 右邻 4(size=1==m) -> ans=4，合并为 {0..4}(size=5) -> 返回 4
// 【复杂度分析】
// 时间复杂度：O(n * alpha(n))，空间复杂度：O(n)，其中 n 为数组长度。
// ============================================================================
// clang-format on

class Solution {
    private int[] p;
    private int[] size;

    public int findLatestStep(int[] arr, int m) {
        // 特判 m == n 时必在最后一步出现
        int n = arr.length;
        if (m == n) {
            return n;
        }
        boolean[] vis = new boolean[n];
        p = new int[n];
        size = new int[n];
        for (int i = 0; i < n; ++i) {
            p[i] = i;
            size[i] = 1;
        }
        int ans = -1;
        for (int i = 0; i < n; ++i) {
            int v = arr[i] - 1;
            // 与左邻合并前检查其长度是否为 m
            if (v > 0 && vis[v - 1]) {
                if (size[find(v - 1)] == m) {
                    ans = i;
                }
                union(v, v - 1);
            }
            // 与右邻合并前检查其长度是否为 m
            if (v < n - 1 && vis[v + 1]) {
                if (size[find(v + 1)] == m) {
                    ans = i;
                }
                union(v, v + 1);
            }
            vis[v] = true;
        }
        return ans;
    }

    private int find(int x) {
        if (p[x] != x) {
            p[x] = find(p[x]);
        }
        return p[x];
    }

    private void union(int a, int b) {
        int pa = find(a), pb = find(b);
        if (pa == pb) {
            return;
        }
        p[pa] = pb;
        size[pb] += size[pa];
    }
}