// clang-format off
// ============================================================================
// 230. 二叉搜索树中第 K 小的元素 - 方法二：预处理结点数
//
// 【题目描述】
// 给定一个二叉搜索树的根节点 root ，和一个整数 k ，请你设计一个算法查找其中第 k 小的元素（k 从 1 开始计数）。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [3,1,4,null,2], k = 1
// 输出：1
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [5,3,6,2,4,null,null,1], k = 3
// 输出：3
//
// 提示：
//
// - 树中的节点数为 n 。
//
// - 1 <= k <= n <= 10^4
//
// - 0 <= Node.val <= 10^4
//
// 进阶：如果二叉搜索树经常被修改（插入/删除操作）并且你需要频繁地查找第 k 小的值，你将如何优化算法？
//
// 【算法思路】
// 若在静态 BST 上频繁查询不同的第 k 小元素，每次重新中序遍历会重复扫描左侧路径。为此可预先统计并缓存每个节点为根的子树节点总数 cnt[node]。
// 查询时从根下行：设左子树节点数为 v。若 v == k - 1，则当前节点正是第 k 小；若 v < k - 1，说明目标在右子树，跳过左子树和根（令 k -= v + 1）并转向右孩子；若 v > k - 1，则只需转向左孩子。
//
// 【图示推演】
// 以 root = [5, 3, 6, 2, 4, null, null, 1], k = 3 为例（括号内为子树大小 cnt）：
//           5(6)
//          ╱   ╲
//        3(4)   6(1)
//        ╱ ╲
//      2(2) 4(1)
//      ╱
//    1(1)
//   在 5 处: 左子树 3 的大小 v=4 > k-1(=2) => 往左走至 3
//   在 3 处: 左子树 2 的大小 v=2 == k-1(=2) => 直接返回 3。
//
// 【复杂度分析】
// 时间复杂度：预处理 O(n)，单次查询 O(H)，其中 H 为树高（频繁查询场景下优势显著）。
// 空间复杂度：O(n)，哈希表 cnt 需存储全树 n 个节点的子树规模。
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
    public int kthSmallest(TreeNode root, int k) {
        BST bst = new BST(root);
        return bst.kthSmallest(k);
    }
}

class BST {
    private TreeNode root;
    private Map<TreeNode, Integer> cnt = new HashMap<>();

    public BST(TreeNode root) {
        this.root = root;
        count(root);
    }

    public int kthSmallest(int k) {
        TreeNode node = root;
        while (node != null) {
            // 查表获取左子树的节点规模 v（左空则为 0）
            int v = node.left == null ? 0 : cnt.get(node.left);
            // v == k-1 表示前面恰有 k-1 个比当前节点小的值，直接命中返回
            if (v == k - 1) {
                return node.val;
            }
            if (v < k - 1) {
                // 剪枝进入右子树时需将名次 k 减去已跳过的 v + 1 个节点
                node = node.right;
                k -= (v + 1);
            } else {
                node = node.left;
            }
        }
        return 0;
    }

    private int count(TreeNode root) {
        if (root == null) {
            return 0;
        }
        // 后序汇总左右子树节点数并记录到哈希表 cnt 中
        int n = 1 + count(root.left) + count(root.right);
        cnt.put(root, n);
        return n;
    }
}