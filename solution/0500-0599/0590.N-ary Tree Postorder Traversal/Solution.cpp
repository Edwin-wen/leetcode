// clang-format off
// ============================================================================
// 590. N 叉树的后序遍历 - 方法一：递归
//
// 【算法思路】
// N 叉树的后序遍历顺序为：先按从左到右的顺序递归遍历所有子树，最后访问当前根节点。
// 递归遇到空指针直接返回；遍历完 children 后再把 root.val 加入结果列表。
//
// 【图示推演】
//         1
//       ╱ | ╲
//      3  2  4     访问顺序: (5 -> 6 -> 3) -> 2 -> 4 -> 1
//     ╱ ╲          结果: [5, 6, 3, 2, 4, 1]
//    5   6
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)（递归调用栈空间），其中 n 为节点数。
// ============================================================================
// clang-format on

/*
// Definition for a Node.
class Node {
public:
    int val;
    vector<Node*> children;

    Node() {}

    Node(int _val) {
        val = _val;
    }

    Node(int _val, vector<Node*> _children) {
        val = _val;
        children = _children;
    }
};
*/

class Solution {
public:
    vector<int> postorder(Node* root) {
        vector<int> ans;
        function<void(Node*)> dfs = [&](Node* root) {
            // 空节点直接返回
            if (!root) {
                return;
            }
            // 先按从左到右顺序递归访问全部子树
            for (auto& child : root->children) {
                dfs(child);
            }
            // 后序位置：子树全部遍历完后再记录根节点值
            ans.push_back(root->val);
        };
        dfs(root);
        return ans;
    }
};
