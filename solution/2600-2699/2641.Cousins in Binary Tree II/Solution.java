// clang-format off
// ============================================================================
// 2641. 二叉树的堂兄弟节点 II - 方法一：两次 DFS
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