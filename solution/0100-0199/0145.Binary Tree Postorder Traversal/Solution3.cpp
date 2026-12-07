// clang-format off
// ============================================================================
// 145. 二叉树的后序遍历 - 方法三：Morris 实现后序遍历
//
// 【题目描述】
// 给你一棵二叉树的根节点 root ，返回其节点值的 后序遍历 。
//
// 示例 1：
//
// 输入：root = [1,null,2,3]
//
// 输出：[3,2,1]
//
// 解释：
//
// [图示见题面]
//
// 示例 2：
//
// 输入：root = [1,2,3,4,5,null,8,null,null,6,7,9]
//
// 输出：[4,6,7,5,2,9,8,3,1]
//
// 解释：
//
// [图示见题面]
//
// 示例 3：
//
// 输入：root = []
//
// 输出：[]
//
// 示例 4：
//
// 输入：root = [1]
//
// 输出：[1]
//
// 提示：
//
// - 树中节点的数目在范围 [0, 100] 内
//
// - -100 <= Node.val <= 100
//
// 进阶：递归算法很简单，你可以通过迭代算法完成吗？
//
// 【算法思路】
// 与方法二同理，利用对称性先以 Morris 方式执行「根 -> 右 -> 左」遍历，再将结果逆序即可得「左 -> 右 -> 根」。
// 1. 若 root 无右子树，记录 root->val 后向左子树 root->left 移动；
// 2. 若 root 有右子树，找右子树的最左节点 next（中序后继）：
//    - 若 next->left 为空：记录 root->val，建线索 next->left = root 后进入 root->right；
//    - 若 next->left == root：断线索 next->left = nullptr 后进入 root->left。
//
// 【图示推演】
// 以 root = [1, null, 2, 3] 为例：
// 1) root=1 有右子 2，最左节点 next=3，3.left=null -> 记 1，连 3.left=1，root=2
// 2) root=2 无右子 -> 记 2，root=2.left=3
// 3) root=3 无右子 -> 记 3，沿线索回到 root=3.left=1
// 4) root=1 发现 3.left==1 -> 断线，root=1.left=null，逆序 [1,2,3] 得 [3,2,1]
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点与边被访问常数次。
// 空间复杂度：O(1)，不计返回结果列表，仅使用常数级指针。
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
    vector<int> postorderTraversal(TreeNode* root) {
        vector<int> ans;
        while (root) {
            // 无右子树时记录当前值并转向左子树（或沿线索回溯）
            if (!root->right) {
                ans.push_back(root->val);
                root = root->left;
            } else {
                // 寻找右子树的最左节点 next（中序后继）
                TreeNode* next = root->right;
                while (next->left && next->left != root) {
                    next = next->left;
                }
                if (next->left != root) {
                    // 首次访问 root：按「根-右-左」先记值、建线索后进入右子树
                    ans.push_back(root->val);
                    next->left = root;
                    root = root->right;
                } else {
                    next->left = nullptr;
                    root = root->left;
                }
            }
        }
        // 将收集到的「根-右-左」序列反转得到后序结果
        reverse(ans.begin(), ans.end());
        return ans;
    }
};