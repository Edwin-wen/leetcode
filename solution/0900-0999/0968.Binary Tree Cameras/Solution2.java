// clang-format off
// ============================================================================
// 968. 监控二叉树 - 方法二：显式栈上的树形 DP
//
// 【题目描述】
// 给定一个二叉树，我们在树的节点上安装摄像头。
//
// 节点上的每个摄影头都可以监视其父对象、自身及其直接子对象。
//
// 计算监控树的所有节点所需的最小摄像头数量。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：[0,0,null,0,0]
// 输出：1
// 解释：如图所示，一台摄像头足以监控所有节点。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：[0,0,null,0,null,0,null,null,0]
// 输出：2
// 解释：需要至少两个摄像头来监视树的所有节点。 上图显示了摄像头放置的有效位置之一。
//
// 提示：
//
// - 给定树的节点数的范围是 [1, 1000]。
//
// - 每个节点的值都是 0。
//
// 【算法思路】
// 树节点最多 1000 个，若二叉树退化为单链，递归后序遍历可能引发调用栈溢出，因此改用显式栈模拟后序遍历。
// 为每个栈帧附带状态标记（0 表示首次访问展开子树，1 表示子树已处理完毕进行状态汇总），按「根(1) -> 右(0) -> 左(0)」顺序压栈。
// 当以状态 1 弹出节点时，其左右子树的 (a, b, c) 三元组已存入哈希映射中，按树形 DP 转移式合并并记录结果即可。
//
// 【图示推演】
// 显式栈模拟后序遍历过程（示例 root -> left -> right）：
//   1. 弹出 (root, 0)：压入 (root, 1), (right, 0), (left, 0)
//   2. 处理 left（展开并汇总）-> sub[left] = (la, lb, lc)
//   3. 处理 right（展开并汇总）-> sub[right] = (ra, rb, rc)
//   4. 弹出 (root, 1)：读取 sub[left] 与 sub[right] 计算 (a, b, c) 存入 sub[root]
//   最终返回 min(sub[root][0], sub[root][1])。
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，显式栈与哈希表各占用 O(n) 空间。
//
// 【语言实现说明】
// 使用 IdentityHashMap 按节点对象引用地址而非 equals 建表，确保不同树节点不会碰撞。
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
    private static final int INF = 1 << 29;

    private static class Frame {
        TreeNode node;
        int state;

        Frame(TreeNode node, int state) {
            this.node = node;
            this.state = state;
        }
    }

    public int minCameraCover(TreeNode root) {
        if (root == null) {
            return 0;
        }
        // 使用 IdentityHashMap 按节点引用标识存储每个节点的三态 DP 结果
        Map<TreeNode, int[]> sub = new IdentityHashMap<>();
        Deque<Frame> stk = new ArrayDeque<>();
        stk.push(new Frame(root, 0));
        while (!stk.isEmpty()) {
            Frame cur = stk.pop();
            // state 为 0 时先压入 state=1 标记节点自身，再压右、左孩子实现迭代后序
            TreeNode node = cur.node;
            if (cur.state == 0) {
                stk.push(new Frame(node, 1));
                if (node.right != null) {
                    stk.push(new Frame(node.right, 0));
                }
                if (node.left != null) {
                    stk.push(new Frame(node.left, 0));
                }
                continue;
            }
            // 弹出 state=1 节点时左右子树结果已就绪，空子树使用默认边界值
            int[] l = node.left == null ? new int[] {INF, 0, 0} : sub.get(node.left);
            int[] r = node.right == null ? new int[] {INF, 0, 0} : sub.get(node.right);
            // 依据树形 DP 转移方程合并计算当前节点的三种状态代价
            int a = 1 + Math.min(Math.min(l[0], l[1]), l[2]) + Math.min(Math.min(r[0], r[1]), r[2]);
            int b = Math.min(Math.min(l[0] + r[1], l[1] + r[0]), l[0] + r[0]);
            int c = l[1] + r[1];
            sub.put(node, new int[] {a, b, c});
        }
        int[] ans = sub.get(root);
        return Math.min(ans[0], ans[1]);
    }
}
