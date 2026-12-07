// clang-format off
// ============================================================================
// 3493. 属性图 - 方法一：哈希表 + DFS
// 【算法思路】
// 先将每个 properties[i] 转换为哈希集合 ss[i] 以去除重复元素，便于准确计算两个属性数组中共有的不同整数个数。
// 枚举所有无序节点对 (i, j)（j < i），统计 ss[i] 与 ss[j] 的交集大小 cnt；若 cnt >= k，则在无向图邻接表 g 中添加双向边 (i, j)。
// 最后使用深度优先搜索（DFS）遍历整张无向图，每从一个未访问节点启动一次 DFS，连通分量计数 ans 加 1。
// 【图示推演】
// 以 properties = [[1,2],[1,1],[3,4],[4,5],[5,6],[7,7]], k = 1 为例：
//   去重集合：s0={1,2}, s1={1}, s2={3,4}, s3={4,5}, s4={5,6}, s5={7}
//   建边 (交集 >= 1)：(0-1), (2-3), (3-4)，节点 5 孤立
//   DFS 遍历连通块：{0,1}, {2,3,4}, {5} -> 共 3 个连通分量。
// 【复杂度分析】
// 时间复杂度：O(n^2 * m)，其中 n 为节点数，m 为每个属性数组长度，两两求交建图耗时 O(n^2 * m)，DFS 耗时 O(n^2)。
// 空间复杂度：O(n * m + n^2)，用于存储去重后的哈希集合数组与无向图邻接表。
// ============================================================================
// clang-format on

class Solution {
    private List<Integer>[] g;
    private boolean[] vis;

    public int numberOfComponents(int[][] properties, int k) {
        int n = properties.length;
        g = new List[n];
        Set<Integer>[] ss = new Set[n];
        Arrays.setAll(g, i -> new ArrayList<>());
        Arrays.setAll(ss, i -> new HashSet<>());
        // 预处理每个属性数组对应的 HashSet 以去除重复值
        for (int i = 0; i < n; ++i) {
            for (int x : properties[i]) {
                ss[i].add(x);
            }
        }
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < i; ++j) {
                // 两两计算集合交集大小，达到阈值 k 则连无向边
                int cnt = 0;
                for (int x : ss[i]) {
                    if (ss[j].contains(x)) {
                        ++cnt;
                    }
                }
                if (cnt >= k) {
                    g[i].add(j);
                    g[j].add(i);
                }
            }
        }

        int ans = 0;
        vis = new boolean[n];
        for (int i = 0; i < n; ++i) {
            // 通过 DFS 统计无向图的连通分量数量
            if (!vis[i]) {
                dfs(i);
                ++ans;
            }
        }
        return ans;
    }

    private void dfs(int i) {
        vis[i] = true;
        for (int j : g[i]) {
            if (!vis[j]) {
                dfs(j);
            }
        }
    }
}
