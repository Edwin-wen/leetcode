// clang-format off
// ============================================================================
// 1586. 二叉搜索树迭代器 II - 方法二：显式栈中序遍历 + 数组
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
