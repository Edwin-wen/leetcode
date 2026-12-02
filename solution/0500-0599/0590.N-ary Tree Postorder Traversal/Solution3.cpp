// clang-format off
// ============================================================================
// 590. N 叉树的后序遍历 - 方法三：显式栈
//
// 【算法思路】
// 为避免 N 叉树深度高达 1000 时递归爆栈，改用显式栈迭代完成遍历。
// 弹出栈顶节点后先写入其值，再按从左到右顺序将子节点入栈，得到「根-右-左」遍历序；最后整体反转（或头插）即还原为「左-右-根」后序遍历。
//
// 【图示推演】
//   stk=[1] -> 弹 1, 正序压 3,2,4 -> stk=[3,2,4]
//   弹 4 -> 弹 2 -> 弹 3, 压 5,6 -> 弹 6 -> 弹 5
//   弹出序列 [1, 4, 2, 3, 6, 5] 反转 -> [5, 6, 3, 2, 4, 1]
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为节点总数。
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
        // 显式栈初始压入根节点
        stack<Node*> stk{{root}};
        while (!stk.empty()) {
            root = stk.top();
            ans.push_back(root->val);
            stk.pop();
            // 正序入栈子节点得到根-右-左遍历序
            for (Node* child : root->children) {
                stk.push(child);
            }
        }
        // 反转结果数组还原为后序遍历
        reverse(ans.begin(), ans.end());
        return ans;
    }
};
