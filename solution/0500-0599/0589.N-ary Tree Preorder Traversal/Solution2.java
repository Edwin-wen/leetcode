// clang-format off
// ============================================================================
// 589. N 叉树的前序遍历 - 方法二：迭代（栈实现）
//
// 【题目描述】
// 给定一个 n 叉树的根节点 root ，返回 其节点值的 前序遍历 。
//
// n 叉树 在输入中按层序遍历进行序列化表示，每组子节点由空值 null 分隔（请参见示例）。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,null,3,2,4,null,5,6]
// 输出：[1,3,5,6,2,4]
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [1,null,2,3,4,5,null,null,6,7,null,8,null,9,10,null,null,11,null,12,null,13,null,null,14]
// 输出：[1,2,3,6,7,11,14,4,8,12,5,9,13,10]
//
// 提示：
//
// - 节点总数在范围 [0, 10^4]内
//
// - 0 <= Node.val <= 10^4
//
// - n 叉树的高度小于或等于 1000
//
// 进阶：递归法很简单，你可以使用迭代法完成此题吗?
//
// 【算法思路】
// 使用显式栈模拟前序遍历：先将根节点入栈。
// 每次从栈顶弹出节点并将其值加入结果列表，随后按从右到左的逆序将所有子节点入栈，从而保证最左子节点最先被弹出。
//
// 【图示推演】
//   树: 1 -> [3, 2, 4],  3 -> [5, 6]
//   stk=[1] -> 弹 1, 逆序压 4,2,3 -> stk=[4, 2, 3]
//   弹 3, 逆序压 6,5 -> stk=[4, 2, 6, 5] -> 依次弹 5, 6, 2, 4 -> [1,3,5,6,2,4]
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为节点数。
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
    public List<Integer> preorder(Node root) {
        // 空树直接返回空列表
        if (root == null) {
            return Collections.emptyList();
        }
        List<Integer> ans = new ArrayList<>();
        Deque<Node> stk = new ArrayDeque<>();
        stk.push(root);
        while (!stk.isEmpty()) {
            // 弹出栈顶节点并记录节点值
            Node node = stk.pop();
            ans.add(node.val);
            List<Node> children = node.children;
            for (int i = children.size() - 1; i >= 0; --i) {
                // 将子节点逆序压入栈中，保证最左子节点位于栈顶
                stk.push(children.get(i));
            }
        }
        return ans;
    }
}