// clang-format off
// ============================================================================
// 1530. 好叶子节点对的数量 - 方法一：递归
// 【题目描述】
// 给你二叉树的根节点 root 和一个整数 distance 。
//
// 如果二叉树中两个 叶 节点之间的 最短路径长度 小于或者等于 distance ，那它们就可以构成一组 好叶子节点对 。
//
// 返回树中 好叶子节点对的数量 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,2,3,null,4], distance = 3
// 输出：1
// 解释：树的叶节点是 3 和 4 ，它们之间的最短路径的长度是 3 。这是唯一的好叶子节点对。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [1,2,3,4,5,6,7], distance = 3
// 输出：2
// 解释：好叶子节点对为 [4,5] 和 [6,7] ，最短路径长度都是 2 。但是叶子节点对 [4,6] 不满足要求，因为它们之间的最短路径长度为 4 。
//
// 示例 3：
//
// 输入：root = [7,1,4,6,null,5,3,null,null,null,null,null,2], distance = 3
// 输出：1
// 解释：唯一的好叶子节点对是 [2,5] 。
//
// 示例 4：
//
// 输入：root = [100], distance = 1
// 输出：0
//
// 示例 5：
//
// 输入：root = [1,1,1], distance = 2
// 输出：1
//
// 提示：
//
// - tree 的节点数在 [1, 2^10] 范围内。
//
// - 每个节点的值都在 [1, 100] 之间。
//
// - 1 <= distance <= 10
//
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