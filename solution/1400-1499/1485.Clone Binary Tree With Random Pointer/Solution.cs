// ============================================================================
// 1485. 克隆含随机指针的二叉树 - 方法一：哈希表 + DFS
//
// 【算法思路】
// 1. 由于 random 指针可能指向任意节点甚至形成环，若直接递归会导致重复创建或死循环。
// 2. 使用哈希表 seen 维护「原节点 -> 拷贝节点」的映射关系。
// 3. 深度优先遍历 dfs(root)：若 root 为空则返回空；若 root 已在 seen 中则直接返回对应拷贝节点；否则先新建 NodeCopy 并立即写入 seen（破环的关键），再依次递归拷贝 left、right 与 random 指针。
//
// 【图示推演】
// 示例：1 -> right: 4 -> left: 7，且 4.random = 7, 7.random = 1
//   dfs(1): 新建 1', seen[1]=1' -> 递归 right=4
//   dfs(4): 新建 4', seen[4]=4' -> 递归 left=7
//   dfs(7): 新建 7', seen[7]=7' -> 递归 random=1 (命中 seen[1]=1')
//   回溯 4: 递归 random=7 (命中 seen[7]=7') -> 完成整棵树深拷贝
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点仅被创建和展开一次。
// - 空间复杂度：O(n)，哈希表与递归调用栈空间均为 O(n)。
// ============================================================================

/*
// Definition for a Node.
public class Node {
    public int val;
    public Node left;
    public Node right;
    public Node random;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _left, Node _right, Node _random) {
        val = _val;
        left = _left;
        right = _right;
        random = _random;
    }
}
*/

public class Solution {
    public NodeCopy CopyRandomBinaryTree(Node root) {
        var seen = new Dictionary<Node, NodeCopy>();
        NodeCopy Dfs(Node root) {
            if (root == null) {
                return null;
            }
            // 若原节点已拷贝则直接返回对应副本
            if (seen.ContainsKey(root)) {
                return seen[root];
            }
            var copy = new NodeCopy(root.val);
            // 先登记映射再递归，防止 random 指针成环导致死循环
            seen[root] = copy;
            copy.left = Dfs(root.left);
            copy.right = Dfs(root.right);
            // 递归克隆 random 指针
            copy.random = Dfs(root.random);
            return copy;
        }
        return Dfs(root);
    }
}
