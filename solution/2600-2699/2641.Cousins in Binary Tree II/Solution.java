// clang-format off
// ============================================================================
// 2641. 二叉树的堂兄弟节点 II - 方法一：两次 DFS
// 【题目描述】
// 给你一棵二叉树的根 root ，请你将每个节点的值替换成该节点的所有 堂兄弟节点值的和 。
//
// 如果两个节点在树中有相同的深度且它们的父节点不同，那么它们互为 堂兄弟 。
//
// 请你返回修改值之后，树的根 root 。
//
// 注意，一个节点的深度指的是从树根节点到这个节点经过的边数。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [5,4,9,1,10,null,7]
// 输出：[0,0,0,7,7,null,11]
// 解释：上图展示了初始的二叉树和修改每个节点的值之后的二叉树。
// - 值为 5 的节点没有堂兄弟，所以值修改为 0 。
// - 值为 4 的节点没有堂兄弟，所以值修改为 0 。
// - 值为 9 的节点没有堂兄弟，所以值修改为 0 。
// - 值为 1 的节点有一个堂兄弟，值为 7 ，所以值修改为 7 。
// - 值为 10 的节点有一个堂兄弟，值为 7 ，所以值修改为 7 。
// - 值为 7 的节点有两个堂兄弟，值分别为 1 和 10 ，所以值修改为 11 。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [3,1,2]
// 输出：[0,0,0]
// 解释：上图展示了初始的二叉树和修改每个节点的值之后的二叉树。
// - 值为 3 的节点没有堂兄弟，所以值修改为 0 。
// - 值为 1 的节点没有堂兄弟，所以值修改为 0 。
// - 值为 2 的节点没有堂兄弟，所以值修改为 0 。
//
// 提示：
//
// - 树中节点数目的范围是 [1, 10^5] 。
//
// - 1 <= Node.val <= 10^4
//
// 【算法思路】
// 一个节点的堂兄弟节点值之和等于「该节点所在层的全部节点值之和」减去「该节点与其亲兄弟节点的值之和」。
// 第一次 DFS 统计每一层的节点值总和 s[depth]；将根节点置 0 后，第二次 DFS 在父节点处计算左右子节点之和 sub，并将存在的子节点值更新为 s[depth + 1] - sub。
// 【图示推演】
// 以 root = [5, 4, 9, 1, 10, null, 7] 为例：
//   第1次 DFS 统计层和: s[0]=5, s[1]=4+9=13, s[2]=1+10+7=18
//   第2次 DFS 替换值  : 根 5 → 0
//     父=5: 子和 sub=4+9=13 → 左4→13-13=0, 右9→13-13=0
//     父=4: 子和 sub=1+10=11 → 左1→18-11=7, 右10→18-11=7；父=9: 子和 sub=7 → 右7→18-7=11
// 【复杂度分析】
// 时间复杂度：O(n)，n 为二叉树节点数，两次 DFS 各访问每个节点一次。
// 空间复杂度：O(n)，层和数组 s 与递归栈最多占用 O(n) 空间。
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
    private List<Integer> s = new ArrayList<>();

    public TreeNode replaceValueInTree(TreeNode root) {
        // 第一次 DFS 计算每层节点值总和
        dfs1(root, 0);
        root.val = 0;
        dfs2(root, 0);
        return root;
    }

    private void dfs1(TreeNode root, int depth) {
        if (root == null) {
            return;
        }
        if (s.size() <= depth) {
            s.add(0);
        }
        // 将当前节点值累加至对应深度的层和列表
        s.set(depth, s.get(depth) + root.val);
        dfs1(root.left, depth + 1);
        dfs1(root.right, depth + 1);
    }

    private void dfs2(TreeNode root, int depth) {
        int l = root.left == null ? 0 : root.left.val;
        int r = root.right == null ? 0 : root.right.val;
        // 求当前节点左右孩子（亲兄弟）之和
        int sub = l + r;
        ++depth;
        if (root.left != null) {
            // 更新左孩子为「子层总和 - 亲兄弟之和」并继续递归
            root.left.val = s.get(depth) - sub;
            dfs2(root.left, depth);
        }
        if (root.right != null) {
            root.right.val = s.get(depth) - sub;
            dfs2(root.right, depth);
        }
    }
}