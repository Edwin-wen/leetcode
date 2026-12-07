// clang-format off
// ============================================================================
// 662. 二叉树最大宽度 - 方法一：BFS 层序遍历（堆式编号）
//
// 【题目描述】
// 给你一棵二叉树的根节点 root ，返回树的 最大宽度 。
//
// 树的 最大宽度 是所有层中最大的 宽度 。
//
// 每一层的 宽度 被定义为该层最左和最右的非空节点（即，两个端点）之间的长度。将这个二叉树视作与满二叉树结构相同，两端点间会出现一些延伸到这一层的 null 节点，这些 null 节点也计入长度。
//
// 题目数据保证答案将会在 32 位 带符号整数范围内。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,3,2,5,3,null,9]
// 输出：4
// 解释：最大宽度出现在树的第 3 层，宽度为 4 (5,3,null,9) 。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [1,3,2,5,null,null,9,6,null,7]
// 输出：7
// 解释：最大宽度出现在树的第 4 层，宽度为 7 (6,null,null,null,null,null,7) 。
//
// 示例 3：
//
// [图示见题面]
//
// 输入：root = [1,3,2,5]
// 输出：2
// 解释：最大宽度出现在树的第 2 层，宽度为 2 (3,2) 。
//
// 提示：
//
// - 树中节点的数目范围是 [1, 3000]
//
// - -100 <= Node.val <= 100
//
// 【算法思路】
// 将二叉树看作满二叉树进行堆式编号：根节点编号为 1，若某节点编号为 i，则其左子节点编号为 2i（即 i << 1），右子节点编号为 2i + 1（即 i << 1 | 1）。
// 使用队列按层进行广度优先遍历，队列中同时保存节点指针与其对应的编号。到达每一层时，当前队列首尾恰好分别是该层最左与最右的非空节点，因此该层宽度为「队尾编号 - 队首编号 + 1」，用于更新全局最大宽度 ans。
// 注意当树较深时编号可能呈指数增长溢出 32 位整数，可在入队下一层子节点时对编号减去当前层首个节点的基准偏移（如 C++ 实现），或在动态精度类型中直接计算。
//
// 【图示推演】
// 示例：root = [1, 3, 2, 5, 3, null, 9]
// 第 1 层：[(1, id=1)] -> 宽度 = 1 - 1 + 1 = 1
// 第 2 层：[(3, id=2), (2, id=3)] -> 宽度 = 3 - 2 + 1 = 2
// 第 3 层：[(5, id=4), (3, id=5), (9, id=7)] -> 宽度 = 7 - 4 + 1 = 4
// 全局最大宽度为 4
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为二叉树节点数，每个节点至多入队和出队各一次。
// - 空间复杂度：O(n)，队列在最宽层最多存储 O(n) 个节点。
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
    public int widthOfBinaryTree(TreeNode root) {
        Deque<Pair<TreeNode, Integer>> q = new ArrayDeque<>();
        q.offer(new Pair<>(root, 1));
        int ans = 0;
        while (!q.isEmpty()) {
            // 每层开始时，队尾编号减队首编号加 1 即为该层包含空洞的最大宽度
            ans = Math.max(ans, q.peekLast().getValue() - q.peekFirst().getValue() + 1);
            for (int n = q.size(); n > 0; --n) {
                var p = q.pollFirst();
                root = p.getKey();
                int i = p.getValue();
                // 非空左子节点以编号 i << 1 入队
                if (root.left != null) {
                    q.offer(new Pair<>(root.left, i << 1));
                }
                // 非空右子节点以编号 i << 1 | 1 入队
                if (root.right != null) {
                    q.offer(new Pair<>(root.right, i << 1 | 1));
                }
            }
        }
        return ans;
    }
}