// clang-format off
// ============================================================================
// 431. 将 N 叉树编码为二叉树 - 方法一：左孩子右兄弟表示法
//
// 【算法思路】
// 经典的「左孩子右兄弟（Left-Child Right-Sibling）」双指针映射可以实现 N 叉树与二叉树之间的无损可逆转换。
// 编码（encode）：N 叉树节点 root 对应二叉树节点 node；node.left 指向第一个孩子 encode(children[0])，而其余孩子 children[1..] 依次串在该左孩子的右指针链（right）上。
// 解码（decode）：二叉树节点 data 还原为 N 叉树节点 node；若 data.left 非空，则从 data.left 出发不断沿 right 指针游走，把沿途每个二叉树节点递归 decode 后加入 node.children。
//
// 【图示推演】
// N 叉树:   1          编码为二叉树:    1
//         ╱ | ╲                         ╱
//        3  2  4                       3
//       ╱ ╲                           ╱ ╲
//      5   6                         5   2
//                                     ╲   ╲
//                                      6   4
//
// 【复杂度分析】
// 时间复杂度：O(n)，编码和解码过程中每个节点恰好处理一次。
// 空间复杂度：O(n)，递归栈深度最坏可达 O(n)（例如树极深或单层兄弟极多导致右链很长）。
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

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */

class Codec {
    // Encodes an n-ary tree to a binary tree.
    public TreeNode encode(Node root) {
        if (root == null) {
            return null;
        }
        TreeNode node = new TreeNode(root.val);
        if (root.children == null || root.children.isEmpty()) {
            return node;
        }
        // 将首个子节点编码后挂到二叉树的左指针
        TreeNode left = encode(root.children.get(0));
        node.left = left;
        // 后续子节点逐个接到前一个兄弟的右指针上
        for (int i = 1; i < root.children.size(); i++) {
            left.right = encode(root.children.get(i));
            left = left.right;
        }
        return node;
    }

    // Decodes your binary tree to an n-ary tree.
    public Node decode(TreeNode data) {
        if (data == null) {
            return null;
        }
        Node node = new Node(data.val, new ArrayList<>());
        if (data.left == null) {
            return node;
        }
        TreeNode left = data.left;
        // 从左指针起沿右链循环解码出全部子节点
        while (left != null) {
            node.children.add(decode(left));
            left = left.right;
        }
        return node;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec codec = new Codec();
// codec.decode(codec.encode(root));
