// clang-format off
// ============================================================================
// 959. 由斜杠划分区域 - 方法一：并查集（四分单元格）
// 【算法思路】
// 将每个 1x1 方格沿两条对角线划分为 4 个三角形区域：0(上)、1(右)、2(下)、3(左)，共 4*n*n 个初始连通块。
// 格间合并：每个格子的 2(下) 与下方格子的 0(上) 合并，1(右) 与右侧格子的 3(左) 合并。格内合并：若为 「╱」 则合并 (0,3) 与 (1,2)；若为 「╲」 则合并 (0,1) 与 (2,3)；若为空格则四块全部合并。每次成功合并使连通块数 size 减 1，最终 size 即为区域数。
// 【图示推演】
// 单个方格 4 块编号：上=0，右=1，下=2，左=3
// 若格内为 「╱」：(0,3) 合并为左上区，(1,2) 合并为右下区
// 若格内为 「╲」：(0,1) 合并为右上区，(2,3) 合并为左下区
// 再通过相邻格的共享边合并，最终剩余连通块数即为答案。
// 【复杂度分析】
// 时间复杂度：O(n^2 * alpha(n^2))。空间复杂度：O(n^2)，存储并查集数组。
// ============================================================================
// clang-format on

class Solution {
    private int[] p;
    private int size;

    public int regionsBySlashes(String[] grid) {
        int n = grid.length;
        size = n * n * 4;
        p = new int[size];
        for (int i = 0; i < p.length; ++i) {
            p[i] = i;
        }
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < n; ++j) {
                int k = i * n + j;
                if (i < n - 1) {
                    // 相邻格子沿共享边合并（下连上、右连左）
                    union(4 * k + 2, (k + n) * 4);
                }
                if (j < n - 1) {
                    union(4 * k + 1, (k + 1) * 4 + 3);
                }
                char v = grid[i].charAt(j);
                if (v == '/') {
                    // 格内为 「╱」：合并上左与右下两对三角形
                    union(4 * k, 4 * k + 3);
                    union(4 * k + 1, 4 * k + 2);
                } else if (v == '\\') {
                    // 格内为 「╲」：合并上右与下左两对三角形
                    union(4 * k, 4 * k + 1);
                    union(4 * k + 2, 4 * k + 3);
                } else {
                    union(4 * k, 4 * k + 1);
                    union(4 * k + 1, 4 * k + 2);
                    union(4 * k + 2, 4 * k + 3);
                }
            }
        }
        return size;
    }

    private int find(int x) {
        if (p[x] != x) {
            p[x] = find(p[x]);
        }
        return p[x];
    }

    private void union(int a, int b) {
        int pa = find(a);
        int pb = find(b);
        if (pa == pb) {
            return;
        }
        p[pa] = pb;
        --size;
    }
}