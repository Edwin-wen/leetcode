// clang-format off
// ============================================================================
// 589. N 叉树的前序遍历 - 方法二：迭代（栈实现）
//
// 【算法思路】
// 使用显式栈模拟前序遍历：先将根节点入栈。
// 每次从栈顶弹出节点并将其值加入结果列表，随后按从右到左的逆序将所有子节点入栈，从而保证最左子节点最先被弹出。
//
// 【图示推演】
//   树: 1 -> [3, 2, 4],  3 -> [5, 6]
//   stk=[1] -> 弹 1, 逆序压 4,2,3 -> stk=[4, 2, 3]
//   弹 3, 逆序压 6,5 -> stk=[4, 2, 6, 5] -> 依次弹 5, 6, 2, 4 -> [1,3,5,6,2,4]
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
    vector<int> preorder(Node* root) {
        // 空树直接返回空向量
        if (!root) return {};
        vector<int> ans;
        stack<Node*> stk;
        stk.push(root);
        // 显式栈弹出当前节点并记录其值
        while (!stk.empty()) {
            Node* node = stk.top();
            ans.push_back(node->val);
            stk.pop();
            auto children = node->children;
            // 按从右到左逆序将子节点入栈，确保左侧子节点先出栈
            for (int i = children.size() - 1; i >= 0; --i) stk.push(children[i]);
        }
        return ans;
    }
};