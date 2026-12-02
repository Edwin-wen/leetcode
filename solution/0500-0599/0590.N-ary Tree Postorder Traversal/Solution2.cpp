// clang-format off
// ============================================================================
// 590. N 叉树的后序遍历 - 方法二：迭代（栈实现）
//
// 【算法思路】
// 后序遍历顺序为「左 -> 右 -> 根」，将其整体反转恰好对应「根 -> 右 -> 左」。
// 借助显式栈从根开始弹出节点写入答案，并按从左到右的顺序压入子节点（这样右子树会先被弹出），最终将序列反转（或直接头插）即可。
//
// 【图示推演】
//   树: 1 -> [3, 2, 4],  3 -> [5, 6]
//   栈按「根-右-左」弹出: 1 -> 4 -> 2 -> 3 -> 6 -> 5
//   整体反转得到后序: [5, 6, 3, 2, 4, 1]
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为节点数。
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
        if (!root) {
            return ans;
        }
        stack<Node*> stk{{root}};
        // 弹出当前节点并先记录，构成根-右-左序列
        while (!stk.empty()) {
            root = stk.top();
            ans.push_back(root->val);
            stk.pop();
            // 从左到右把子节点入栈，使最右子节点先被弹出
            for (Node* child : root->children) {
                stk.push(child);
            }
        }
        // 将根-右-左序列整体反转为后序左-右-根
        reverse(ans.begin(), ans.end());
        return ans;
    }
};