// clang-format off
// ============================================================================
// 2940. 找到 Alice 和 Bob 可以相遇的建筑 - 方法一：离线排序 + 离散化树状数组
//
// 【算法思路】
// 将每个查询规范化为 l <= r：若 l == r 或 heights[l] < heights[r]，两人可直接于建筑 r 相遇；否则需在 r 右侧寻找满足 heights[j] > heights[l] 的最小下标 j。
// 将查询按右端点 r 降序离线排序，维护指针 j 从 n - 1 向左扫描，把所有 j > r 的建筑按离散化后的「逆序高度名次」插入维护前缀最小下标的树状数组中；随后查询严格高于 heights[l] 的最小下标即可。
//
// 【图示推演】
// 以 heights = [6, 4, 8, 5, 2, 7], queries = [[0, 1], [0, 3]] 为例：
//   按 r 降序处理查询：
//     q=[0, 3] (l=0, r=3, h[0]=6 >= h[3]=5): 先将 j=5 (h=7), j=4 (h=2) 插入树状数组
//       查询高度 > 6 的最小下标 -> 命中 j=5，ans[1] = 5
//     q=[0, 1] (l=0, r=1, h[0]=6 >= h[1]=4): 再将 j=3 (h=5), j=2 (h=8) 插入树状数组
//       查询高度 > 6 的最小下标 -> 命中 j=2，ans[0] = 2
//
// 【复杂度分析】
// 时间复杂度：O((n + m) log n + m log m)，其中 n、m 分别为建筑数与查询数。
// 空间复杂度：O(n + m)，用于存储离散化数组、树状数组及离线索引。
// ============================================================================
// clang-format on

class BinaryIndexedTree {
    private final int inf = 1 << 30;
    private int n;
    private int[] c;

    public BinaryIndexedTree(int n) {
        this.n = n;
        c = new int[n + 1];
        Arrays.fill(c, inf);
    }

    public void update(int x, int v) {
        while (x <= n) {
            c[x] = Math.min(c[x], v);
            x += x & -x;
        }
    }

    public int query(int x) {
        int mi = inf;
        while (x > 0) {
            mi = Math.min(mi, c[x]);
            x -= x & -x;
        }
        return mi == inf ? -1 : mi;
    }
}

class Solution {
    public int[] leftmostBuildingQueries(int[] heights, int[][] queries) {
        int n = heights.length;
        int m = queries.length;
        for (int i = 0; i < m; ++i) {
            if (queries[i][0] > queries[i][1]) {
                queries[i] = new int[] {queries[i][1], queries[i][0]};
            }
        }
        Integer[] idx = new Integer[m];
        for (int i = 0; i < m; ++i) {
            idx[i] = i;
        }
        // 将查询下标按右端点 r 从大到小离线排序
        Arrays.sort(idx, (i, j) -> queries[j][1] - queries[i][1]);
        int[] s = heights.clone();
        Arrays.sort(s);
        int[] ans = new int[m];
        int j = n - 1;
        BinaryIndexedTree tree = new BinaryIndexedTree(n);
        for (int i : idx) {
            int l = queries[i][0], r = queries[i][1];
            while (j > r) {
                // 将建筑高度离散化并反向映射，使「高度更大」转为树状数组前缀
                int k = n - Arrays.binarySearch(s, heights[j]) + 1;
                tree.update(k, j);
                --j;
            }
            // 若两人同位置或左侧建筑更矮，可直接在建筑 r 相遇
            if (l == r || heights[l] < heights[r]) {
                ans[i] = r;
            } else {
                int k = n - Arrays.binarySearch(s, heights[l]);
                // 在树状数组中查询所有高度严格大于 heights[l] 的最左建筑下标
                ans[i] = tree.query(k);
            }
        }
        return ans;
    }
}