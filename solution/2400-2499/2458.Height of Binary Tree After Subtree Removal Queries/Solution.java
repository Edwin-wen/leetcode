// clang-format off
// ============================================================================
// 2458. 移除子树后的二叉树高度 - 方法一：两次 DFS
//
// 【算法思路】
// 第一次 DFS（后序遍历）计算并缓存每个节点作为根的子树高度 d[node]（节点数，空节点为 0）。
// 第二次 DFS（前序遍历）携带两个参数向下传递：当前节点深度 depth（根深度为 0）与「移除当前节点子树后整棵树的剩余高度」rest，并记录 res[node->val] = rest。
// 向左右子树递归时：移除左子树后，剩余树高为 max(rest, depth + d[node->right])；移除右子树后，剩余树高为 max(rest, depth + d[node->left])。查询时直接 O(1) 查表 res[q]。
//
// 【图示推演】
// 示例：树 1 -> (左3 -> 左2, 右4 -> 右5), 查询移除 4
// 第1次 DFS 求子树高 d: d[2]=1, d[3]=2, d[5]=1, d[4]=2, d[1]=3
// 第2次 DFS: 根1(depth=0, rest=0)
//   -> 进右子4: rest = max(0, 0 + d[3]) = 2 -> res[4] = 2
// 查询 4 直接返回 res[4] = 2
//
// 【复杂度分析】
// - 时间复杂度：O(n + m)，两次 DFS 遍历所有节点耗时 O(n)，回答 m 次查询耗时 O(m)。
// - 空间复杂度：O(n)，哈希表 d、结果数组 res 及递归栈均占用 O(n) 空间。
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
    private Map<TreeNode, Integer> d = new HashMap<>();
    private int[] res;

    public int[] treeQueries(TreeNode root, int[] queries) {
        f(root);
        res = new int[d.size() + 1];
        d.put(null, 0);
        dfs(root, -1, 0);
        int m = queries.length;
        int[] ans = new int[m];
        for (int i = 0; i < m; ++i) {
            ans[i] = res[queries[i]];
        }
        return ans;
    }

    private void dfs(TreeNode root, int depth, int rest) {
        if (root == null) {
            return;
        }
        ++depth;
        // 记录移除当前节点子树后的整树高度
        res[root.val] = rest;
        // 向左右孩子传递各自被移除后的剩余最大树高
        dfs(root.left, depth, Math.max(rest, depth + d.get(root.right)));
        dfs(root.right, depth, Math.max(rest, depth + d.get(root.left)));
    }

    private int f(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int l = f(root.left), r = f(root.right);
        // 第一次 DFS 预处理每个节点的子树高度
        d.put(root, 1 + Math.max(l, r));
        return d.get(root);
    }
}