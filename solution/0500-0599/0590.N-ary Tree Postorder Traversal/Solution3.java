// clang-format off
// ============================================================================
// 590. N 叉树的后序遍历 - 方法三：显式栈
//
// 【题目描述】
// 给定一个 n 叉树的根节点 root ，返回 其节点值的 后序遍历 。
//
// n 叉树 在输入中按层序遍历进行序列化表示，每组子节点由空值 null 分隔（请参见示例）。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,null,3,2,4,null,5,6]
// 输出：[5,6,3,2,4,1]
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [1,null,2,3,4,5,null,null,6,7,null,8,null,9,10,null,null,11,null,12,null,13,null,null,14]
// 输出：[2,6,14,11,7,3,12,8,4,13,9,10,5,1]
//
// 提示：
//
// - 节点总数在范围 [0, 10^4] 内
//
// - 0 <= Node.val <= 10^4
//
// - n 叉树的高度小于或等于 1000
//
// 进阶：递归法很简单，你可以使用迭代法完成此题吗?
//
// 【算法思路】
// 为避免 N 叉树深度高达 1000 时递归爆栈，改用显式栈迭代完成遍历。
// 弹出栈顶节点后先写入其值，再按从左到右顺序将子节点入栈，得到「根-右-左」遍历序；最后整体反转（或头插）即还原为「左-右-根」后序遍历。
//
// 【图示推演】
//   stk=[1] -> 弹 1, 正序压 3,2,4 -> stk=[3,2,4]
//   弹 4 -> 弹 2 -> 弹 3, 压 5,6 -> 弹 6 -> 弹 5
//   弹出序列 [1, 4, 2, 3, 6, 5] 反转 -> [5, 6, 3, 2, 4, 1]
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为节点总数。
//
// 【语言实现说明】
// 利用 LinkedList.addFirst 头插，将根-右-左弹出序列直接构造为左-右-根后序。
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
    public List<Integer> postorder(Node root) {
        LinkedList<Integer> ans = new LinkedList<>();
        if (root == null) {
            return ans;
        }
        Deque<Node> stk = new ArrayDeque<>();
        stk.offer(root);
        while (!stk.isEmpty()) {
            // 弹出栈尾节点
            root = stk.pollLast();
            // 头插节点值直接形成后序序列
            ans.addFirst(root.val);
            // 顺序入栈子节点确保右子树优先出栈
            for (Node child : root.children) {
                stk.offer(child);
            }
        }
        return ans;
    }
}
