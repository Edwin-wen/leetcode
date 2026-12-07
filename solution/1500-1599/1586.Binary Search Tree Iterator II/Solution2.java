// clang-format off
// ============================================================================
// 1586. 二叉搜索树迭代器 II - 方法二：显式栈中序遍历 + 数组
//
// 【题目描述】
// 实现二叉搜索树（BST）的中序遍历迭代器 BSTIterator 类：
//
// - BSTIterator(TreeNode root) 初始化 BSTIterator 类的实例。二叉搜索树的根节点 root 作为构造函数的参数传入。内部指针使用一个不存在于树中且小于树中任意值的数值来初始化。
//
// - boolean hasNext() 如果当前指针在中序遍历序列中，存在右侧数值，返回 true ，否则返回 false 。
//
// - int next() 将指针在中序遍历序列中向右移动，然后返回移动后指针所指数值。
//
// - boolean hasPrev() 如果当前指针在中序遍历序列中，存在左侧数值，返回 true ，否则返回 false 。
//
// - int prev() 将指针在中序遍历序列中向左移动，然后返回移动后指针所指数值。
//
// 注意，虽然我们使用树中不存在的最小值来初始化内部指针，第一次调用 next() 需要返回二叉搜索树中最小的元素。
//
// 你可以假设 next() 和 prev() 的调用总是有效的。即，当 next()/prev() 被调用的时候，在中序遍历序列中一定存在下一个/上一个元素。
//
// 进阶：你可以不提前遍历树中的值来解决问题吗？
//
// 示例 1:
//
// [图示见题面]
//
// 输入
// ["BSTIterator", "next", "next", "prev", "next", "hasNext", "next", "next", "next", "hasNext", "hasPrev", "prev", "prev"]
// [[[7, 3, 15, null, null, 9, 20]], [null], [null], [null], [null], [null], [null], [null], [null], [null], [null], [null], [null]]
// 输出
// [null, 3, 7, 3, 7, true, 9, 15, 20, false, true, 15, 9]
//
// 解释
//  // 划线的元素表示指针当前的位置。
// BSTIterator bSTIterator = new BSTIterator([7, 3, 15, null, null, 9, 20]); // 当前状态为 <u> </u> [3, 7, 9, 15, 20]
// bSTIterator.next(); // 状态变为 [<u>3</u>, 7, 9, 15, 20], 返回 3
// bSTIterator.next(); // 状态变为 [3, <u>7</u>, 9, 15, 20], 返回 7
// bSTIterator.prev(); // 状态变为 [<u>3</u>, 7, 9, 15, 20], 返回 3
// bSTIterator.next(); // 状态变为 [3, <u>7</u>, 9, 15, 20], 返回 7
// bSTIterator.hasNext(); // 返回 true
// bSTIterator.next(); // 状态变为 [3, 7, <u>9</u>, 15, 20], 返回 9
// bSTIterator.next(); // 状态变为 [3, 7, 9, <u>15</u>, 20], 返回 15
// bSTIterator.next(); // 状态变为 [3, 7, 9, 15, <u>20</u>], 返回 20
// bSTIterator.hasNext(); // 返回 false
// bSTIterator.hasPrev(); // 返回 true
// bSTIterator.prev(); // 状态变为 [3, 7, 9, <u>15</u>, 20], 返回 15
// bSTIterator.prev(); // 状态变为 [3, 7, <u>9</u>, 15, 20], 返回 9
//
// 提示:
//
// - 树中节点个数的范围是 [1, 10^5] 。
//
// - 0 <= Node.val <= 10^6
//
// - 最多调用 10^5 次 hasNext、 next、 hasPrev 和 prev 。
//
// 【算法思路】
// 1. 当节点数达 10^5 且树退化为左链时，递归中序可能导致调用栈溢出，因此改用显式栈模拟中序遍历。
// 2. 栈帧记录 (node, state)：首次弹出 (state == 0) 时依次压入 (node, 1) 与左子节点 (node.left, 0)；再次弹出 (state == 1) 时将 node.val 写入 nums 并压入右子节点 (node.right, 0)。
// 3. 遍历结束后得到有序数组 nums，指针 i 初值为 -1，前进与回退操作均为 O(1) 下标移动。
//
// 【图示推演】
// BST: 7 的左子为 3，右子为 15 -> 初始栈 [(7, 0)]
// 弹 (7,0) -> 压 (7,1), (3,0) -> 弹 (3,0) -> 压 (3,1), (null,0)
// 弹 (3,1) -> nums=[3] -> 弹 (7,1) -> nums=[3,7], 压 (15,0)
// 最终 nums = [3, 7, 15]，指针 i 在数组上 O(1) 前进与回退
//
// 【复杂度分析】
// - 时间复杂度：构造 O(n)，单次 next/prev/hasNext/hasPrev 均为 O(1)。
// - 空间复杂度：O(n)，用于存储中序数组与显式栈。
// ============================================================================
// clang-format on

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class BSTIterator {
    private static class Frame {
        TreeNode node;
        int state;

        Frame(TreeNode node, int state) {
            this.node = node;
            this.state = state;
        }
    }

    private List<Integer> nums = new ArrayList<>();
    private int i = -1;

    public BSTIterator(TreeNode root) {
        if (root == null) {
            return;
        }
        Deque<Frame> stk = new ArrayDeque<>();
        // 显式栈存储 (节点, 状态)，0 表示首次访问，1 表示左子树已处理完
        stk.push(new Frame(root, 0));
        while (!stk.isEmpty()) {
            Frame cur = stk.pop();
            TreeNode node = cur.node;
            if (cur.state == 0) {
                // 先压回当前节点（状态 1），再压入左子节点以保证左-根-右顺序
                stk.push(new Frame(node, 1));
                if (node.left != null) {
                    stk.push(new Frame(node.left, 0));
                }
                continue;
            }
            // 记录当前节点值后压入右子节点
            nums.add(node.val);
            if (node.right != null) {
                stk.push(new Frame(node.right, 0));
            }
        }
    }

    public boolean hasNext() {
        return i < nums.size() - 1;
    }

    public int next() {
        return nums.get(++i);
    }

    public boolean hasPrev() {
        return i > 0;
    }

    public int prev() {
        return nums.get(--i);
    }
}

/**
 * Your BSTIterator object will be instantiated and called as such:
 * BSTIterator obj = new BSTIterator(root);
 * boolean param_1 = obj.hasNext();
 * int param_2 = obj.next();
 * boolean param_3 = obj.hasPrev();
 * int param_4 = obj.prev();
 */
