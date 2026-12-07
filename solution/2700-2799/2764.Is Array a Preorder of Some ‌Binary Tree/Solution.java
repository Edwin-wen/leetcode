// clang-format off
// ============================================================================
// 2764. 数组是否表示某二叉树的前序遍历 - 方法一：DFS
// 【题目描述】
// 给定一个以 0 为起始索引的整数 二维数组 nodes ，你的任务是确定给定的数组是否表示某个 二叉 树的 前序 遍历。
//
// 对于每个索引 i ，nodes[i] = [id, parentId] ，其中 id 是索引 i 处节点的 id，parentId 是其在树中的父节点 id（如果该节点没有父节点，则 parentId = -1 ）。
//
// 如果给定的数组表示某个树的前序遍历，则返回 true ，否则返回 false 。
//
// 注意：树的 前序 遍历是一种递归的遍历方式，它首先访问当前节点，然后对左子节点进行前序遍历，最后对右子节点进行前序遍历。
//
// 示例 1：
//
// 输入：nodes = [[0,-1],[1,0],[2,0],[3,2],[4,2]]
// 输出：true
// 解释：给定的 nodes 数组可以构成下面图片中的树。
// 我们可以验证这是树的前序遍历，首先访问节点 0，然后对左子节点进行前序遍历，即 [1] ，然后对右子节点进行前序遍历，即 [2,3,4] 。
//
// [图示见题面]
//
// 示例 2：
//
// 输入：nodes = [[0,-1],[1,0],[2,0],[3,1],[4,1]]
// 输出：false
// 解释：给定的 nodes 数组可以构成下面图片中的树。
// 对于前序遍历，首先访问节点 0，然后对左子节点进行前序遍历，即 [1,3,4]，但是我们可以看到在给定的顺序中，2 位于 1 和 3 之间，因此它不是树的前序遍历。
//
// [图示见题面]
//
// 提示：
//
// - 1 <= nodes.length <= 10^5
//
// - nodes[i].length == 2
//
// - 0 <= nodes[i][0] <= 10^5
//
// - -1 <= nodes[i][1] <= 10^5
//
// - 生成的输入保证 nodes 可以组成二叉树。
//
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