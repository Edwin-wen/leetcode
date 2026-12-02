// clang-format off
// ============================================================================
// 1506. 找到 N 叉树的根节点 - 方法一：位运算
// 【算法思路】
// 在 tree 数组中，除根节点外，每个节点都会出现两次：一次作为数组元素，一次作为其父节点的子节点；唯独根节点只出现一次。
// 利用异或运算 a ^ a = 0 的性质，将所有节点的值及其所有子节点的值全部异或到 x 中，成对出现的非根节点值相互抵消，最终 x 即为根节点的值，再遍历一次找到对应节点即可。
// 【图示推演】
// 树: 1 -> [2, 3], 3 -> [4]
// 遍历节点及其孩子异或: (1 ^ 2 ^ 3) ^ (2) ^ (3 ^ 4) ^ (4) = 1
// 再次遍历 tree 找到 node.val == 1 -> 返回根节点 1
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(1)，其中 n 为节点总数。
// ============================================================================
// clang-format on

/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> children;


    public Node() {
        children = new ArrayList<Node>();
    }

    public Node(int _val) {
        val = _val;
        children = new ArrayList<Node>();
    }

    public Node(int _val,ArrayList<Node> _children) {
        val = _val;
        children = _children;
    }
};
*/

class Solution {
    public Node findRoot(List<Node> tree) {
        int x = 0;
        for (Node node : tree) {
            // 将所有节点值纳入异或和
            x ^= node.val;
            for (Node child : node.children) {
                // 将所有子节点值纳入异或和，最终仅剩根节点值
                x ^= child.val;
            }
        }
        for (int i = 0;; ++i) {
            // 遍历找回值等于 x 的根节点对象
            if (tree.get(i).val == x) {
                return tree.get(i);
            }
        }
    }
}