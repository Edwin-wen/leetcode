// clang-format off
// ============================================================================
// 1261. 在受污染的二叉树中查找元素 - 方法一：DFS + 哈希表
//
// 【题目描述】
// 给出一个满足下述规则的二叉树：
//
// - root.val == 0
//
// - 对于任意 treeNode：
//
// - 如果 treeNode.val 为 x 且 treeNode.left != null，那么 treeNode.left.val == 2 * x + 1
//
// - 如果 treeNode.val 为 x 且 treeNode.right != null，那么 treeNode.right.val == 2 * x + 2
//
// 现在这个二叉树受到「污染」，所有的 treeNode.val 都变成了 -1。
//
// 请你先还原二叉树，然后实现 FindElements 类：
//
// - FindElements(TreeNode* root) 用受污染的二叉树初始化对象，你需要先把它还原。
//
// - bool find(int target) 判断目标值 target 是否存在于还原后的二叉树中并返回结果。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：
// ["FindElements","find","find"]
// [[[-1,null,-1]],[1],[2]]
// 输出：
// [null,false,true]
// 解释：
// FindElements findElements = new FindElements([-1,null,-1]);
// findElements.find(1); // return False
// findElements.find(2); // return True
//
// 示例 2：
//
// [图示见题面]
//
// 输入：
// ["FindElements","find","find","find"]
// [[[-1,-1,-1,-1,-1]],[1],[3],[5]]
// 输出：
// [null,true,true,false]
// 解释：
// FindElements findElements = new FindElements([-1,-1,-1,-1,-1]);
// findElements.find(1); // return True
// findElements.find(3); // return True
// findElements.find(5); // return False
//
// 示例 3：
//
// [图示见题面]
//
// 输入：
// ["FindElements","find","find","find","find"]
// [[[-1,null,-1,-1,null,-1]],[2],[3],[4],[5]]
// 输出：
// [null,true,false,false,true]
// 解释：
// FindElements findElements = new FindElements([-1,null,-1,-1,null,-1]);
// findElements.find(2); // return True
// findElements.find(3); // return False
// findElements.find(4); // return False
// findElements.find(5); // return True
//
// 提示：
//
// - TreeNode.val == -1
//
// - 二叉树的高度不超过 20
//
// - 节点的总数在 [1, 10^4] 之间
//
// - 调用 find() 的总次数在 [1, 10^4] 之间
//
// - 0 <= target <= 10^6
//
// 【算法思路】
// 二叉树节点值满足固定递推规则：根节点为 0，任意值为 x 的节点其左子节点为 2 * x + 1，右子节点为 2 * x + 2。
// 在构造函数中将 root->val 置为 0 后执行一次 DFS，自顶向下还原每个节点的真实值，并同步将所有节点值存入哈希集合 s。
// 调用 find(target) 时直接查询 target 是否在哈希集合 s 中即可，单次查询达到 O(1)。
//
// 【图示推演】
// 受污染树: [-1, null, -1]
// DFS 还原: root = 0 -> right = 2*0+2 = 2 -> 集合 s = {0, 2}
// find(1) -> false; find(2) -> true
//
// 【复杂度分析】
// 时间复杂度：初始化 O(n)，单次 find 查询 O(1)，其中 n 为二叉树节点数。
// 空间复杂度：O(n)，用于存储所有节点值的哈希集合与 DFS 递归栈。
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
class FindElements {
    private Set<Integer> s = new HashSet<>();

    public FindElements(TreeNode root) {
        // 初始化根节点值为 0 并通过 DFS 还原整棵二叉树
        root.val = 0;
        dfs(root);
    }

    public boolean find(int target) {
        // 哈希集合 O(1) 判断目标值是否存在
        return s.contains(target);
    }

    private void dfs(TreeNode root) {
        s.add(root.val);
        if (root.left != null) {
            // 依据 2*x+1 与 2*x+2 规则恢复左右子节点值
            root.left.val = root.val * 2 + 1;
            dfs(root.left);
        }
        if (root.right != null) {
            root.right.val = root.val * 2 + 2;
            dfs(root.right);
        }
    }
}

/**
 * Your FindElements object will be instantiated and called as such:
 * FindElements obj = new FindElements(root);
 * boolean param_1 = obj.find(target);
 */