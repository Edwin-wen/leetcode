// clang-format off
// ============================================================================
// 979. 在二叉树中分配硬币 - 方法一：后序遍历（子树净流量统计）
//
// 【题目描述】
// 给你一个有 n 个结点的二叉树的根结点 root ，其中树中每个结点 node 都对应有 node.val 枚硬币。整棵树上一共有 n 枚硬币。
//
// 在一次移动中，我们可以选择两个相邻的结点，然后将一枚硬币从其中一个结点移动到另一个结点。移动可以是从父结点到子结点，或者从子结点移动到父结点。
//
// 返回使每个结点上 只有 一枚硬币所需的 最少 移动次数。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [3,0,0]
// 输出：2
// 解释：一枚硬币从根结点移动到左子结点，一枚硬币从根结点移动到右子结点。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [0,3,0]
// 输出：3
// 解释：将两枚硬币从根结点的左子结点移动到根结点（两次移动）。然后，将一枚硬币从根结点移动到右子结点。
//
// 提示：
//
// - 树中节点的数目为 n
//
// - 1 <= n <= 100
//
// - 0 <= Node.val <= n
//
// - 所有 Node.val 的值之和是 n
//
// 【算法思路】
// 整棵树共有 n 个节点和 n 枚硬币。每条父子边上净流过的硬币数量，只取决于其下方子树的硬币盈亏。
// 定义 dfs(node) 返回以 node 为根的子树的硬币超载量（子树总硬币数 - 子树节点数）：正数表示需向父节点移出，负数表示需从父节点移入。
// 递归取得左右子树的超载量 left 和 right 后，连接左右孩子的两条边分别必须承载 |left| 和 |right| 次单步移动，将其累加到答案；再向上返回 left + right + node.val - 1。
//
// 【图示推演】
// 以 root = [0, 3, 0] 为例：
//   左孩子(val=3)：left=0, right=0 -> 返回 0+0+3-1 = +2（多出 2 枚）
//   右孩子(val=0)：left=0, right=0 -> 返回 0+0+0-1 = -1（缺少 1 枚）
//   根节点(val=0)：ans += |+2| + |-1| = 3，返回 2 + (-1) + 0 - 1 = 0
//   总最少移动次数为 3。
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(h)，其中 n 为节点数，h 为树高（递归栈开销）。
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
class Solution {
public:
    int distributeCoins(TreeNode* root) {
        int ans = 0;
        function<int(TreeNode*)> dfs = [&](TreeNode* root) -> int {
            // 空节点无硬币也无需求，净超载量为 0
            if (!root) {
                return 0;
            }
            int left = dfs(root->left);
            int right = dfs(root->right);
            // 左右子树与当前节点之间的边各需流过 |left| 和 |right| 枚硬币
            ans += abs(left) + abs(right);
            // 向父节点返回整棵子树的硬币净盈余（或净缺口）
            return left + right + root->val - 1;
        };
        dfs(root);
        return ans;
    }
};