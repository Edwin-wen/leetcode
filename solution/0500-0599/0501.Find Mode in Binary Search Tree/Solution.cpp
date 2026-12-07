// clang-format off
// ============================================================================
// 501. 二叉搜索树中的众数 - 方法一：递归中序遍历
//
// 【题目描述】
// 给你一个含重复值的二叉搜索树（BST）的根节点 root ，找出并返回 BST 中的所有 众数（即，出现频率最高的元素）。
//
// 如果树中有不止一个众数，可以按 任意顺序 返回。
//
// 假定 BST 满足如下定义：
//
// - 结点左子树中所含节点的值 小于等于 当前节点的值
//
// - 结点右子树中所含节点的值 大于等于 当前节点的值
//
// - 左子树和右子树都是二叉搜索树
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,null,2,2]
// 输出：[2]
//
// 示例 2：
//
// 输入：root = [0]
// 输出：[0]
//
// 提示：
//
// - 树中节点的数目在范围 [1, 10^4] 内
//
// - -10^5 <= Node.val <= 10^5
//
// 进阶：你可以不使用额外的空间吗？（假设由递归产生的隐式调用栈的开销不被计算在内）
//
// 【算法思路】
// 利用 BST 中序遍历结果为非降序序列的性质，所有相等的节点值在中序访问时必定连续出现。
// 递归中序过程中维护前驱值 prev、当前值连续出现次数 cnt 与历史最大频次 mx：若 cnt > mx 则清空并重建答案列表；若 cnt == mx 则将当前值追加进答案。
//
// 【图示推演】
// 以 BST [1, null, 2, 2] 为例，中序访问序列：1 -> 2 -> 2
// 访问 1：cnt=1 > mx(0) -> mx=1, ans=[1], prev=1
// 访问 2：2!=1 -> cnt=1 == mx(1) -> ans=[1,2], prev=2
// 访问 2：2==2 -> cnt=2 > mx(1) -> mx=2, ans=[2] -> 最终返回 [2]
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)（递归调用栈深度，最坏退化为链时 O(n)）。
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
    TreeNode* prev;
    int mx, cnt;
    vector<int> ans;

    vector<int> findMode(TreeNode* root) {
        dfs(root);
        return ans;
    }

    void dfs(TreeNode* root) {
        if (!root) return;
        dfs(root->left);
        // 若当前值与中序前驱相同则累加连续次数，否则重置为 1
        cnt = prev != nullptr && prev->val == root->val ? cnt + 1 : 1;
        // 发现更高频次时清空旧答案并更新最大频次 mx
        if (cnt > mx) {
            ans.clear();
            ans.push_back(root->val);
            mx = cnt;
        // 频次追平最大值时追加为并列众数
        } else if (cnt == mx)
            ans.push_back(root->val);
        prev = root;
        dfs(root->right);
    }
};