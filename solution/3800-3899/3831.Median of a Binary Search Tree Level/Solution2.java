// clang-format off
// ============================================================================
// 3831. 二叉搜索树某一层的中位数 - 方法二：显式栈中序遍历
//
// 【题目描述】
// 给定一棵 二叉搜索树（BST）的根结点 root 和一个整数 level。
//
// 根节点位于第 0 层。每一层代表与根节点的距离。
//
// 返回给定 level 中所有节点值的中位数。如果该层不存在或没有节点，则返回 -1。
//
// 中位数 定义为将该层的值按 非降序 排序后中间的元素。如果该层的值的数量为偶数，则返回 向上 中位数（排序后两个中间元素中较大的那个）。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [4,null,5,null,7], level = 2
//
// 输出：7
//
// 解释：
//
// 位于 level = 2 的节点是 [7]。中位数是 7。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [6,3,8], level = 1
//
// 输出：8
//
// 解释：
//
// 位于 level = 1 的节点是 [3, 8]。有两个可能的中位数，因此较大的那个 8 是答案。
//
// 示例 3：
//
// [图示见题面]
//
// 输入：root = [2,1], level = 2
//
// 输出：-1
//
// 解释：
//
// 在 level = 2 没有节点，所以答案是 -1。
//
// 提示：
//
// - 树中节点的数量在 [1, 2 * 10^5] 范围内。
//
// - 1 <= Node.val <= 10^6
//
// - 0 <= level <= 2 * 10^5
//
// 【算法思路】
// 由于树中节点数可达 2 * 10^5，退化为单链时递归 DFS 可能导致调用栈溢出，因此改用显式栈模拟中序遍历。
// 栈中元素为三元组 (node, depth, state)：state=0 表示首次进入该节点，先将其以 state=1 重新压栈，再压入左子节点 (node.left, depth+1, 0)；state=1 表示左子树已遍历完毕，若 depth == level 则收集 node.val，再压入右子节点 (node.right, depth+1, 0)。最终取 nums[len(nums) / 2] 或 -1。
//
// 【图示推演】
// 以 root = [6, 3, 8], level = 1 为例（栈顶在右）：
//   初始: [(6,0,0)] -> 展开左子: [(6,0,1), (3,1,0)]
//   弹出 (3,1,0) 展开 -> 弹出 (3,1,1) 收集 3 -> nums=[3]
//   弹出 (6,0,1) 压右子 (8,1,0) -> 弹出 (8,1,1) 收集 8 -> nums=[3, 8]
//   返回 nums[2 / 2] = 8。
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点至多入栈、出栈两次。
// - 空间复杂度：O(n)，显式栈与结果列表最多存储 O(n) 个元素。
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
class Solution {
    private static class Frame {
        TreeNode node;
        int i;
        int state;

        Frame(TreeNode node, int i, int state) {
            this.node = node;
            this.i = i;
            this.state = state;
        }
    }

    public int levelMedian(TreeNode root, int level) {
        List<Integer> nums = new ArrayList<>();
        if (root == null) {
            return -1;
        }
        Deque<Frame> stk = new ArrayDeque<>();
        stk.push(new Frame(root, 0, 0));
        while (!stk.isEmpty()) {
            Frame cur = stk.pop();
            TreeNode node = cur.node;
            // 首次访问节点时先压入自身（state=1）再压入左子节点
            if (cur.state == 0) {
                stk.push(new Frame(node, cur.i, 1));
                if (node.left != null) {
                    stk.push(new Frame(node.left, cur.i + 1, 0));
                }
                continue;
            }
            // 左子树处理完毕，若当前深度等于 level 则收集节点值
            if (cur.i == level) {
                nums.add(node.val);
            }
            if (node.right != null) {
                // 压入右子节点，完成「左-根-右」显式栈中序遍历
                stk.push(new Frame(node.right, cur.i + 1, 0));
            }
        }
        return nums.isEmpty() ? -1 : nums.get(nums.size() / 2);
    }
}
