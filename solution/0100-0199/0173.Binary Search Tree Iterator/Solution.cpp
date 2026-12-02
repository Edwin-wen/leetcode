// clang-format off
// ============================================================================
// 173. 二叉搜索树迭代器 - 方法一：递归
//
// 【算法思路】
// 二叉搜索树（BST）的中序遍历序列恰好是严格递增序列。
// 在构造函数中一次性递归执行「左 -> 根 -> 右」中序遍历，将所有节点值按升序存入数组 vals，并初始化读取指针 cur = 0。
// next() 直接返回 vals[cur++]，hasNext() 判断 cur < vals.size()，单次调用均为严格 O(1)。
//
// 【图示推演】
// BST:     7
//         ╱ ╲
//        3   15
//           ╱  ╲
//          9   20
//   构造中序展平 -> vals = [3, 7, 9, 15, 20], cur = 0
//   next()->3 (cur=1), next()->7 (cur=2), hasNext()->true (2<5)
//
// 【复杂度分析】
// 时间复杂度：构造为 O(n)，next() 与 hasNext() 均为 O(1)。
// 空间复杂度：O(n)，需要数组存储树中全部 n 个节点的值。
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
class BSTIterator {
public:
    vector<int> vals;
    int cur;
    BSTIterator(TreeNode* root) {
        cur = 0;
        // 构造阶段完成全树中序遍历，将升序结果扁平化存至 vals
        inorder(root);
    }

    int next() {
        // 直接按游标 cur 依次返回下一个最小元素
        return vals[cur++];
    }

    bool hasNext() {
        // 游标未越界说明仍有后继节点
        return cur < vals.size();
    }

    void inorder(TreeNode* root) {
        if (root) {
            inorder(root->left);
            vals.push_back(root->val);
            inorder(root->right);
        }
    }
};

/**
 * Your BSTIterator object will be instantiated and called as such:
 * BSTIterator* obj = new BSTIterator(root);
 * int param_1 = obj->next();
 * bool param_2 = obj->hasNext();
 */