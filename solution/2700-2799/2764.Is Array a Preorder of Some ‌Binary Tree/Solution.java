// clang-format off
// ============================================================================
// 2764. 数组是否表示某二叉树的前序遍历 - 方法一：DFS
// 【算法思路】
// 1. 根据 nodes 中每个节点的 [id, parentId] 建立父节点到子节点列表的邻接表 g（保持原出现顺序）。
// 2. 从根节点 nodes[0][0] 开始做前序 DFS，并用指针 k 指向当前应匹配的 nodes[k][0]。
// 3. 若当前访问节点不等于 nodes[k][0] 则返回 false；否则 k 加 1 并依次递归子节点，最终还需确认 k == nodes.length（所有节点均被访问）。
// 【图示推演】
// 例: nodes = [[0,-1],[1,0],[2,0],[3,2],[4,2]]
// 建图: g[0]=[1,2], g[2]=[3,4]
// DFS(0): 匹配 k=0(0) -> k=1 -> DFS(1): 匹配 k=1(1) -> k=2
//        -> DFS(2): 匹配 k=2(2) -> k=3 -> DFS(3), DFS(4) 匹配 k=3,4 -> k=5 == n -> true
// 【复杂度分析】
// 时间复杂度：O(n)；空间复杂度：O(n)，其中 n 为节点数。
// ============================================================================
// clang-format on

class Solution {
    private Map<Integer, List<Integer>> g = new HashMap<>();
    private List<List<Integer>> nodes;
    private int k;

    public boolean isPreorder(List<List<Integer>> nodes) {
        this.nodes = nodes;
        // 按输入顺序建立父节点到子节点列表的映射
        for (var node : nodes) {
            g.computeIfAbsent(node.get(1), key -> new ArrayList<>()).add(node.get(0));
        }
        // 需前序匹配成功且恰好遍历完所有节点
        return dfs(nodes.get(0).get(0)) && k == nodes.size();
    }

    private boolean dfs(int i) {
        // 校验当前 DFS 访问的节点是否与前序序列第 k 项一致
        if (i != nodes.get(k).get(0)) {
            return false;
        }
        ++k;
        for (int j : g.getOrDefault(i, List.of())) {
            if (!dfs(j)) {
                return false;
            }
        }
        return true;
    }
}