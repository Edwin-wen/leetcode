// clang-format off
// ============================================================================
// 1586. 二叉搜索树迭代器 II - 方法二：显式栈中序遍历 + 数组
//
// 【算法思路】
// 1. 当节点数达 10^5 且树退化为左链时，递归中序可能导致调用栈溢出，因此改用显式栈模拟中序遍历。
// 2. 栈帧记录 (node, state)：首次弹出 (state == 0) 时依次压入 (node, 1) 与左子节点 (node.left, 0)；再次弹出 (state == 1) 时将 node.val 写入 nums 并压入右子节点 (node.right, 0)。
// 3. 遍历结束后得到有序数组 nums，指针 i 初值为 -1，前进与回退操作均为 O(1) 下标移动。
//
// 【图示推演】
// BST: 7 的左子为 3，右子为 15 -> 初始栈 [(7, 0)]
// 弹 (7,0) -> 压 (7,1), (3,0) -> 弹 (3,0) -> 压 (3,1), (null,0)
// 弹 (3,1) -> nums=[3] -> 弹 (7,1) -> nums=[3,7], 压 (15,0)
// 最终 nums = [3, 7, 15]，指针 i 在数组上 O(1) 前进与回退
//
// 【复杂度分析】
// - 时间复杂度：构造 O(n)，单次 next/prev/hasNext/hasPrev 均为 O(1)。
// - 空间复杂度：O(n)，用于存储中序数组与显式栈。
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
    BSTIterator(TreeNode* root) {
        // 显式栈存储 (节点, 状态)，0 表示首次访问，1 表示左子树已处理完
        vector<pair<TreeNode*, int>> stk{{root, 0}};
        while (!stk.empty()) {
            auto [node, state] = stk.back();
            stk.pop_back();
            if (!node) {
                continue;
            }
            if (state == 0) {
                // 先压回当前节点（状态 1），再压入左子节点以保证左-根-右顺序
                stk.emplace_back(node, 1);
                stk.emplace_back(node->left, 0);
                continue;
            }
            nums.push_back(node->val);
            // 记录当前节点值后压入右子节点
            stk.emplace_back(node->right, 0);
        }
        n = nums.size();
    }

    bool hasNext() {
        return i < n - 1;
    }

    int next() {
        return nums[++i];
    }

    bool hasPrev() {
        return i > 0;
    }

    int prev() {
        return nums[--i];
    }

private:
    vector<int> nums;
    int i = -1;
    int n = 0;
};

/**
 * Your BSTIterator object will be instantiated and called as such:
 * BSTIterator* obj = new BSTIterator(root);
 * bool param_1 = obj->hasNext();
 * int param_2 = obj->next();
 * bool param_3 = obj->hasPrev();
 * int param_4 = obj->prev();
 */
