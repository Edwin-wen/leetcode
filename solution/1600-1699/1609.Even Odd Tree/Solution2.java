// clang-format off
// ============================================================================
// 1609. 奇偶树 - 方法二：DFS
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