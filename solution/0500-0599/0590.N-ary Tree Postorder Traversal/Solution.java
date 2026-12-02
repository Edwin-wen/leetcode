// clang-format off
// ============================================================================
// 590. N 叉树的后序遍历 - 方法一：递归
//
// 【算法思路】
// N 叉树的后序遍历顺序为：先按从左到右的顺序递归遍历所有子树，最后访问当前根节点。
// 递归遇到空指针直接返回；遍历完 children 后再把 root.val 加入结果列表。
//
// 【图示推演】
//         1
//       ╱ | ╲
//      3  2  4     访问顺序: (5 -> 6 -> 3) -> 2 -> 4 -> 1
//     ╱ ╲          结果: [5, 6, 3, 2, 4, 1]
//    5   6
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)（递归调用栈空间），其中 n 为节点数。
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
    private List<Integer> ans = new ArrayList<>();

    public List<Integer> postorder(Node root) {
        dfs(root);
        return ans;
    }

    private void dfs(Node root) {
        // 空节点直接结束
        if (root == null) {
            return;
        }
        // 先递归遍历所有子节点
        for (Node child : root.children) {
            dfs(child);
        }
        // 最后将当前节点值加入答案
        ans.add(root.val);
    }
}
