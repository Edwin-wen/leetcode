// clang-format off
// ============================================================================
// 429. N 叉树的层序遍历 - 方法二：深度优先搜索（DFS）
//
// 【算法思路】
// 递归函数 dfs(root, i) 携带当前节点所处的深度下标 i（根节点深度为 0）。
// 访问节点时若答案列表长度 <= i，说明尚未为第 i 层分配容器，先追加一个空列表；再将 root.val 放入 ans[i]。
// 由于同一层总是按照「从左到右」递归各子节点，因此每一层的节点值天然按从左到右的顺序填入 ans[i]。
//
// 【图示推演】
// 以 root = [1, null, 3, 2, 4, null, 5, 6] 为例：
//   dfs(1, 0) -> ans[0].add(1)
//     dfs(3, 1) -> ans[1].add(3)
//       dfs(5, 2) -> ans[2].add(5);  dfs(6, 2) -> ans[2].add(6)
//     dfs(2, 1) -> ans[1].add(2);  dfs(4, 1) -> ans[1].add(4)
//   最终 ans = [[1], [3, 2, 4], [5, 6]]
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点恰好被递归访问一次。
// 空间复杂度：O(n)，最坏情况树退化为链，递归栈深度为 O(n)。
// ============================================================================
// clang-format on

/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> children;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, List<Node> _children) {
        val = _val;
        children = _children;
    }
};
*/

class Solution {
    private List<List<Integer>> ans = new ArrayList<>();

    public List<List<Integer>> levelOrder(Node root) {
        dfs(root, 0);
        return ans;
    }

    private void dfs(Node root, int i) {
        if (root == null) {
            return;
        }
        // 首次访问第 i 层时新建子列表
        if (ans.size() <= i) {
            ans.add(new ArrayList<>());
        }
        // 将当前节点写入第 i 层并先自增 i 供后续子节点递归使用
        ans.get(i++).add(root.val);
        // 依次深度优先遍历所有子节点
        for (Node child : root.children) {
            dfs(child, i);
        }
    }
}