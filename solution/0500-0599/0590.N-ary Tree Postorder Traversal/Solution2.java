// clang-format off
// ============================================================================
// 590. N 叉树的后序遍历 - 方法二：迭代（栈实现）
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
// 后序遍历顺序为「左 -> 右 -> 根」，将其整体反转恰好对应「根 -> 右 -> 左」。
// 借助显式栈从根开始弹出节点写入答案，并按从左到右的顺序压入子节点（这样右子树会先被弹出），最终将序列反转（或直接头插）即可。
//
// 【图示推演】
//   树: 1 -> [3, 2, 4],  3 -> [5, 6]
//   栈按「根-右-左」弹出: 1 -> 4 -> 2 -> 3 -> 6 -> 5
//   整体反转得到后序: [5, 6, 3, 2, 4, 1]
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为节点数。
//
// 【语言实现说明】
// 使用 LinkedList 的 addFirst 进行 O(1) 头插，按根-右-左遍历直接生成后序序列。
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
            // 从栈尾弹出当前节点
            root = stk.pollLast();
            // 头插到结果链表首部，自动完成序列逆序
            ans.addFirst(root.val);
            // 正序压入子节点使靠右子节点先出栈
            for (Node child : root.children) {
                stk.offer(child);
            }
        }
        return ans;
    }
}