// ============================================================================
// 1743. 从相邻元素对还原数组 - 方法一：哈希表建图 + 线性递推
//
// 【算法思路】
// 数组中的所有相邻元素对构成一条无向链（路径图）：除了首尾两个端点的度数为 1 外，其余内部节点的度数均为 2。
// 1. 用哈希表 g 建立无向邻接表，记录每个元素的所有相邻元素。
// 2. 找到任意一个度数为 1 的端点作为 ans[0]，其唯一邻居作为 ans[1]。
// 3. 从 i = 2 开始线性递推：ans[i-1] 的两个邻居中，不等于前驱 ans[i-2] 的那个即为 ans[i]。
//
// 【图示推演】
// 例：adjacentPairs = [[2,1], [3,4], [3,2]]
//   邻接表 g = {1:[2], 2:[1,3], 3:[4,2], 4:[3]}
//   选度为 1 的端点 1 -> ans[0]=1, ans[1]=2
//   i=2: g[2]=[1,3]，排除 ans[0]=1 -> ans[2]=3
//   i=3: g[3]=[4,2]，排除 ans[1]=2 -> ans[3]=4 -> 返回 [1, 2, 3, 4]
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为原数组长度，建图与线性还原各需 O(n)。
// - 空间复杂度：O(n)，哈希表邻接表存储 n 个节点及 2(n-1) 条有向边。
// ============================================================================

public class Solution {
    public int[] RestoreArray(int[][] adjacentPairs) {
        int n = adjacentPairs.Length + 1;
        Dictionary<int, List<int>> g = new Dictionary<int, List<int>>();

        foreach (int[] e in adjacentPairs) {
            int a = e[0], b = e[1];
            if (!g.ContainsKey(a)) {
                g[a] = new List<int>();
            }
            if (!g.ContainsKey(b)) {
                g[b] = new List<int>();
            }
            // 构建无向邻接表
            g[a].Add(b);
            g[b].Add(a);
        }

        int[] ans = new int[n];

        foreach (var entry in g) {
            // 找到度数为 1 的端点作为起点 ans[0] 及其唯一邻居 ans[1]
            if (entry.Value.Count == 1) {
                ans[0] = entry.Key;
                ans[1] = entry.Value[0];
                break;
            }
        }

        for (int i = 2; i < n; ++i) {
            List<int> v = g[ans[i - 1]];
            // 在两个邻居中排除前驱 ans[i-2]，确定 ans[i]
            ans[i] = v[1] == ans[i - 2] ? v[0] : v[1];
        }

        return ans;
    }
}
