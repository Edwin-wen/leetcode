// clang-format off
// ============================================================================
// 1609. 奇偶树 - 方法二：DFS
// 【题目描述】
// 如果一棵二叉树满足下述几个条件，则可以称为 奇偶树 ：
//
// - 二叉树根节点所在层下标为 0 ，根的子节点所在层下标为 1 ，根的孙节点所在层下标为 2 ，依此类推。
//
// - 偶数下标 层上的所有节点的值都是 奇 整数，从左到右按顺序 严格递增
//
// - 奇数下标 层上的所有节点的值都是 偶 整数，从左到右按顺序 严格递减
//
// 给你二叉树的根节点，如果二叉树为 奇偶树 ，则返回 true ，否则返回 false 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,10,4,3,null,7,9,12,8,6,null,null,2]
// 输出：true
// 解释：每一层的节点值分别是：
// 0 层：[1]
// 1 层：[10,4]
// 2 层：[3,7,9]
// 3 层：[12,8,6,2]
// 由于 0 层和 2 层上的节点值都是奇数且严格递增，而 1 层和 3 层上的节点值都是偶数且严格递减，因此这是一棵奇偶树。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [5,4,2,3,3,7]
// 输出：false
// 解释：每一层的节点值分别是：
// 0 层：[5]
// 1 层：[4,2]
// 2 层：[3,3,7]
// 2 层上的节点值不满足严格递增的条件，所以这不是一棵奇偶树。
//
// 示例 3：
//
// [图示见题面]
//
// 输入：root = [5,9,1,3,5,7]
// 输出：false
// 解释：1 层上的节点值应为偶数。
//
// 示例 4：
//
// 输入：root = [1]
// 输出：true
//
// 示例 5：
//
// 输入：root = [11,8,6,1,3,9,11,30,20,18,16,12,10,4,2,17]
// 输出：true
//
// 提示：
//
// - 树中节点数在范围 [1, 10^5] 内
//
// - 1
//
// 【算法思路】
// 先序遍历（根 -> 左 -> 右）访问同一深度的节点时，天然保持从左到右的顺序。
// 用哈希表 d 记录每一层 i 最近一次访问到的节点值 prev：递归到达节点时，按层号奇偶性校验当前节点值的奇偶性与严格单调性，校验通过后更新 d[i] = root.val 并继续递归左右子树。
// 【图示推演】
// 以 root = [1, 10, 4, 3, null, 7, 9] 为例（先序遍历）：
// dfs(1, 0): 偶层，1 > 0 且为奇 -> d[0] = 1
// dfs(10, 1): 奇层，10 < INF 且为偶 -> d[1] = 10
// dfs(3, 2): 偶层，3 > 0 且为奇 -> d[2] = 3；后续访问 4 更新 d[1]=4，访问 7, 9 依次校验并更新 d[2]
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点仅被递归访问一次。
// 空间复杂度：O(n)，哈希表与递归调用栈空间均不超过 O(n)。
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
    private Map<Integer, Integer> d = new HashMap<>();

    public boolean isEvenOddTree(TreeNode root) {
        return dfs(root, 0);
    }

    private boolean dfs(TreeNode root, int i) {
        if (root == null) {
            return true;
        }
        boolean even = i % 2 == 0;
        // 读取第 i 层前驱值，首次到达该层时取对应哨兵值
        int prev = d.getOrDefault(i, even ? 0 : 1000001);
        // 偶数层校验奇数与严格递增
        if (even && (root.val % 2 == 0 || prev >= root.val)) {
            return false;
        }
        // 奇数层校验偶数与严格递减
        if (!even && (root.val % 2 == 1 || prev <= root.val)) {
            return false;
        }
        // 更新第 i 层最近访问到的节点值
        d.put(i, root.val);
        return dfs(root.left, i + 1) && dfs(root.right, i + 1);
    }
}