// clang-format off
// ============================================================================
// 230. 二叉搜索树中第 K 小的元素 - 方法二：预处理结点数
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
 * struct TreeNode {
 *     int val;
 *     TreeNode *left;
 *     TreeNode *right;
 *     TreeNode() : val(0), left(nullptr), right(nullptr) {}
 *     TreeNode(int x) : val(x), left(nullptr), right(nullptr) {}
 *     TreeNode(int x, TreeNode *left, TreeNode *right) : val(x), left(left), right(right) {}
 * };
 */
class BST {
public:
    BST(TreeNode* root)
        : root(root) {
        count(root);
    }

    int kthSmallest(int k) {
        TreeNode* node = root;
        while (node) {
            // 读取当前节点左子树的节点总数（空树视作 0）
            int v = !node->left ? 0 : cnt[node->left];
            // 左子树恰有 k-1 个更小节点，则当前节点正是第 k 小
            if (v == k - 1) return node->val;
            if (v < k - 1) {
                // 左子树不足 k-1 个，跳过左子树及当前根共 v+1 个节点并转向右子树
                node = node->right;
                k -= (v + 1);
            } else
                node = node->left;
        }
        return 0;
    }

private:
    TreeNode* root;
    unordered_map<TreeNode*, int> cnt;

    int count(TreeNode* root) {
        if (!root) return 0;
        int n = 1 + count(root->left) + count(root->right);
        // 后序统计并缓存每棵子树的节点规模，供查询时 O(1) 查表
        cnt[root] = n;
        return n;
    }
};

class Solution {
public:
    int kthSmallest(TreeNode* root, int k) {
        BST bst(root);
        return bst.kthSmallest(k);
    }
};