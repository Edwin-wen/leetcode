// clang-format off
// ============================================================================
// 1161. 最大层内元素和 - 方法二：DFS
// 【算法思路】
// 使用数组 s 记录各层的节点值总和，其中 s[i] 对应第 i + 1 层（0-indexed 深度）。
// 深度优先遍历二叉树，若首次到达深度 i 则向 s 追加当前节点值，否则累加到 s[i]；遍历结束后扫描数组 s，找出最大值首次出现的下标并加 1 返回。
// 【图示推演】
// 以 root = [1, 7, 0, 7, -8, null, null] 为例：
//   DFS 累加各深度节点值 -> s = [1, 7+0, 7+(-8)] = [1, 7, -1]
//   扫描 s：最大值 7 首次出现在下标 1
//   返回 1 + 1 = 2。
// 【复杂度分析】
// 时间复杂度：O(n)，遍历所有节点一次；空间复杂度：O(n)，递归栈及层和数组大小均为 O(h) ≤ O(n)。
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

    public int maxLevelSum(TreeNode root) {
        dfs(root, 0);
        int mx = Integer.MIN_VALUE;
        int ans = 0;
        for (int i = 0; i < s.size(); ++i) {
            // 从第 1 层起扫描，严格大于时更新最大层和与层号
            if (mx < s.get(i)) {
                mx = s.get(i);
                ans = i + 1;
            }
        }
        return ans;
    }

    private void dfs(TreeNode root, int i) {
        if (root == null) {
            return;
        }
        // 首次到达深度 i 时新增层和，否则累加到 s[i]
        if (i == s.size()) {
            s.add(root.val);
        } else {
            s.set(i, s.get(i) + root.val);
        }
        // 递归遍历左右子树并将深度加 1
        dfs(root.left, i + 1);
        dfs(root.right, i + 1);
    }
}