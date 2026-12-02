// clang-format off
// ============================================================================
// 1530. 好叶子节点对的数量 - 方法一：递归
// 【算法思路】
// 二叉树中好叶子节点对总数等于：左子树内部对数 + 右子树内部对数 + 跨越当前根节点的左右叶子对数。
// 对当前根节点，分别 DFS 统计左、右子树中到根距离为 d (< distance) 的叶子节点频次数组 cnt1、cnt2，再双重枚举满足 i + j <= distance 的组合累加 cnt1[i] * cnt2[j]。
// 【图示推演】
// 以 root = [1, 2, 3, null, 4], distance = 3 为例：
//   节点 2、3 内部无好叶子对
//   根节点 1: 左子树叶子 4 距根为 2 (cnt1[2]=1)，右子树叶子 3 距根为 1 (cnt2[1]=1)
//   2 + 1 <= 3 -> 累加 cnt1[2] * cnt2[1] = 1 -> 返回 1。
// 【复杂度分析】
// 时间复杂度：O(n * d^2 + n * h)，n 为节点数，h 为树高，d 为 distance。
// 空间复杂度：O(h + d)，递归栈及距离计数数组开销。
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
    public int countPairs(TreeNode root, int distance) {
        if (root == null) {
            return 0;
        }
        // 递归累加左右子树各自内部的好叶子节点对数
        int ans = countPairs(root.left, distance) + countPairs(root.right, distance);
        int[] cnt1 = new int[distance];
        int[] cnt2 = new int[distance];
        dfs(root.left, cnt1, 1);
        dfs(root.right, cnt2, 1);
        for (int i = 0; i < distance; ++i) {
            for (int j = 0; j < distance; ++j) {
                if (i + j <= distance) {
                    // 枚举左右子树叶子到根距离，和不超过 distance 即配对
                    ans += cnt1[i] * cnt2[j];
                }
            }
        }
        return ans;
    }

    void dfs(TreeNode root, int[] cnt, int i) {
        if (root == null || i >= cnt.length) {
            return;
        }
        // 到达叶子节点时记录其到当前根的距离频次
        if (root.left == null && root.right == null) {
            ++cnt[i];
            return;
        }
        dfs(root.left, cnt, i + 1);
        dfs(root.right, cnt, i + 1);
    }
}