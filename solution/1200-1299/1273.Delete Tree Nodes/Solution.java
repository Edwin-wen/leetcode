// clang-format off
// ============================================================================
// 1273. 删除树节点 - 方法一：后序 DFS
// 【算法思路】
// 先根据 parent 数组构建邻接表 g，其中 g[i] 存储节点 i 的所有子节点。
// 使用后序深度优先搜索 dfs(i)，返回以节点 i 为根的子树的二元组（子树权值之和 s，子树剩余有效节点数 m）。
// 递归累加所有子节点的权值和与剩余节点数后，若当前子树总权值 s == 0，则整棵子树被删除，将 m 置为 0。
// 【图示推演】
// 示例 1：nodes = 7, parent = [-1,0,0,1,2,2,2], value = [1,-2,4,0,-2,-1,-1]
//   树结构：0(1) -> [1(-2) -> [3(0)], 2(4) -> [4(-2), 5(-1), 6(-1)]]
//   后序回溯：
//     dfs(3) -> (0, 0)  (权和为 0，删去)
//     dfs(1) -> (-2+0, 1+0) = (-2, 1)
//     dfs(4)=(-2,1), dfs(5)=(-1,1), dfs(6)=(-1,1)
//     dfs(2) -> (4-2-1-1, 1+1+1+1) = (0, 0)  (权和为 0，整棵子树删去)
//     dfs(0) -> (1-2+0, 1+1+0) = (-1, 2) -> 答案为 2
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点仅访问一次；空间复杂度：O(n)，用于存储邻接表和递归栈。
// ============================================================================
// clang-format on

class Solution {
    private List<Integer>[] g;
    private int[] value;

    public int deleteTreeNodes(int nodes, int[] parent, int[] value) {
        g = new List[nodes];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (int i = 1; i < nodes; ++i) {
            // 根据父节点关系构建树结构
            g[parent[i]].add(i);
        }
        this.value = value;
        return dfs(0)[1];
    }

    private int[] dfs(int i) {
        int[] res = new int[] {value[i], 1};
        // 后序递归累加子树的权值之和与有效节点数
        for (int j : g[i]) {
            int[] t = dfs(j);
            res[0] += t[0];
            res[1] += t[1];
        }
        // 当前子树权和为 0，整棵子树删除
        if (res[0] == 0) {
            res[1] = 0;
        }
        return res;
    }
}
