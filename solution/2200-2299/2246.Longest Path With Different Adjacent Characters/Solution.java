// clang-format off
// ============================================================================
// 2246. 相邻字符不同的最长路径 - 方法一：树形 DP（递归 DFS）
// 【算法思路】
// 根据 parent 构建有根树邻接表 g，对每个节点 i 定义 dfs(i) 返回从 i 出发向下的最长合法路径边数。
// 遍历子节点 j 时，先递归求出 x = dfs(j) + 1；仅当 s[i] != s[j] 时，该向下链可接入 i。
// 此时用当前已记录的最长合法向下链 mx 与新链 x 拼接更新全局最长边数 ans = max(ans, mx + x)，再更新 mx = max(mx, x)。最终返回 ans + 1（节点数 = 边数 + 1）。
// 【图示推演】
// 以 parent = [-1,0,0,1,1,2], s = 「abacbe」 为例：
//       0(a)
//      ╱    ╲
//    1(b)   2(a)
//    ╱  ╲     ╲
//  3(c) 4(b)  5(e)
// dfs(1): 3(c)!=1(b) 得 x=1 -> mx=1, ans=1; 4(b)==1(b) 跳过 -> 返回 1
// dfs(2): 5(e)!=2(a) 得 x=1 -> mx=1, ans=1 -> 返回 1
// dfs(0): 1(b)!=0(a) 得 x=2 -> ans=max(1, 0+2)=2; 2(a)==0(a) 跳过 -> 返回 ans + 1 = 3。
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点仅被 DFS 访问一次。
// 空间复杂度：O(n)，用于存储邻接表与递归调用栈。
// ============================================================================
// clang-format on

class Solution {
    private List<Integer>[] g;
    private String s;
    private int ans;

    public int longestPath(int[] parent, String s) {
        int n = parent.length;
        g = new List[n];
        this.s = s;
        Arrays.setAll(g, k -> new ArrayList<>());
        for (int i = 1; i < n; ++i) {
            g[parent[i]].add(i);
        }
        dfs(0);
        return ans + 1;
    }

    private int dfs(int i) {
        int mx = 0;
        for (int j : g[i]) {
            // 递归计算子节点 j 向下的最长合法链长并加上当前边
            int x = dfs(j) + 1;
            // 仅当相邻节点字符不同时，才可拼接并更新全局答案
            if (s.charAt(i) != s.charAt(j)) {
                ans = Math.max(ans, mx + x);
                // 维护从节点 i 向下的最长合法链长
                mx = Math.max(mx, x);
            }
        }
        return mx;
    }
}
