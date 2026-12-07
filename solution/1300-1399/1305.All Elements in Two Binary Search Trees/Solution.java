// clang-format off
// ============================================================================
// 1305. 两棵二叉搜索树中的所有元素 - 方法一：DFS + 归并
// 【题目描述】
// 给你 root1 和 root2 这两棵二叉搜索树。请你返回一个列表，其中包含 两棵树 中的所有整数并按 升序 排序。.
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root1 = [2,1,4], root2 = [1,0,3]
// 输出：[0,1,1,2,3,4]
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root1 = [1,null,8], root2 = [8,1]
// 输出：[1,1,8,8]
//
// 提示：
//
// - 每棵树的节点数在 [0, 5000] 范围内
//
// - -10^5 <= Node.val <= 10^5
//
// 【算法思路】
// 二叉搜索树（BST）的中序遍历结果天然是有序（升序）序列。
// 分别对 root1 和 root2 进行中序遍历得到有序数组 a 与 b，再用双指针归并两个有序数组，即可在线性时间内得到全局升序结果。
// 【图示推演】
// 示例: root1 = [2,1,4], root2 = [1,0,3]
// 中序遍历 root1 -> a = [1, 2, 4]
// 中序遍历 root2 -> b = [0, 1, 3]
// 双指针归并: 0 < 1 -> [0]; 1 <= 1 -> [0,1]; 1 < 2 -> [0,1,1]; 2 < 3 -> [0,1,1,2]; 3 < 4 -> [0,1,1,2,3]; 余 4 -> [0,1,1,2,3,4]
// 【复杂度分析】
// 时间复杂度：O(n + m)，中序遍历与双指针归并均各访问每个节点一次。
// 空间复杂度：O(n + m)，用于存储两棵树的中序遍历结果及递归栈。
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
    public List<Integer> getAllElements(TreeNode root1, TreeNode root2) {
        List<Integer> a = new ArrayList<>();
        List<Integer> b = new ArrayList<>();
        // 对两棵 BST 分别执行中序遍历获取升序列表
        dfs(root1, a);
        dfs(root2, b);
        int m = a.size(), n = b.size();
        int i = 0, j = 0;
        List<Integer> ans = new ArrayList<>();
        // 双指针归并两个有序列表
        while (i < m && j < n) {
            if (a.get(i) <= b.get(j)) {
                ans.add(a.get(i++));
            } else {
                ans.add(b.get(j++));
            }
        }
        while (i < m) {
            ans.add(a.get(i++));
        }
        while (j < n) {
            ans.add(b.get(j++));
        }
        return ans;
    }

    private void dfs(TreeNode root, List<Integer> nums) {
        if (root == null) {
            return;
        }
        // 中序遍历左子树、当前节点、右子树
        dfs(root.left, nums);
        nums.add(root.val);
        dfs(root.right, nums);
    }
}
