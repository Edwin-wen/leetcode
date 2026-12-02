// clang-format off
// ============================================================================
// 886. 可能的二分法 - 方法二：并查集
//
// 【算法思路】
// 根据二分图的性质：对于任意一个人 i，他不喜欢的所有人 g[i] 必须分在同一组（彼此在同一个并查集集合中），且不能与 i 自己在同一集合中。
// 遍历每个人 i 及其所有讨厌的对象 j：若 find(i) == find(j)，说明两人被迫同组产生冲突，返回 false；否则将 j 与 g[i][0] 合并到同一集合。全部检查无冲突则返回 true。
//
// 【图示推演】
// 示例：n = 3, dislikes = [[1, 2], [1, 3], [2, 3]]（下标转为 0, 1, 2）
// i=0: g[0]=[1, 2] -> 合并 1 和 2（集合 {0}, {1, 2}）
// i=1: g[1]=[0, 2] -> 检查 j=2 时 find(1) == find(2) 冲突！
// 返回 false
//
// 【复杂度分析】
// - 时间复杂度：O(n + m * alpha(n))，其中 alpha 为反阿克曼函数，近似常数。
// - 空间复杂度：O(n + m)，邻接表与并查集父指针数组。
// ============================================================================
// clang-format on

class Solution {
    private int[] p;

    public boolean possibleBipartition(int n, int[][] dislikes) {
        p = new int[n];
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (int i = 0; i < n; ++i) {
            p[i] = i;
        }
        for (var e : dislikes) {
            int a = e[0] - 1, b = e[1] - 1;
            g[a].add(b);
            g[b].add(a);
        }
        for (int i = 0; i < n; ++i) {
            for (int j : g[i]) {
                // 若 i 与讨厌对象 j 属于同一集合则产生冲突
                if (find(i) == find(j)) {
                    return false;
                }
                // 将 i 讨厌的所有对象合并到同一集合中
                p[find(j)] = find(g[i].get(0));
            }
        }
        return true;
    }

    private int find(int x) {
        if (p[x] != x) {
            // 并查集路径压缩
            p[x] = find(p[x]);
        }
        return p[x];
    }
}