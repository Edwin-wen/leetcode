// clang-format off
// ============================================================================
// 589. N 叉树的前序遍历 - 方法三：显式栈
//
// 【算法思路】
// 题目中 N 叉树最大深度可达 1000，深链递归容易触发栈溢出风险，因此采用显式栈进行迭代先序遍历。
// 空树直接返回空列表；非空时将根入栈，循环弹出节点记入答案并将子节点从右往左压栈，直至栈空。
//
// 【图示推演】
//   初始 stk = [1] (root)
//   弹出 1 -> ans=[1], 子节点 [3,2,4] 逆序入栈得 [4,2,3]
//   弹出 3 -> ans=[1,3], 子节点 [5,6] 逆序入栈得 [4,2,6,5] -> 最终 [1,3,5,6,2,4]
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
    vector<int> preorder(Node* root) {
        // 空树返回空结果
        if (!root) return {};
        vector<int> ans;
        stack<Node*> stk;
        stk.push(root);
        // 使用显式栈迭代，避免链状深树递归爆栈
        while (!stk.empty()) {
            Node* node = stk.top();
            ans.push_back(node->val);
            stk.pop();
            auto children = node->children;
            // 从右到左将子节点压入栈中
            for (int i = children.size() - 1; i >= 0; --i) stk.push(children[i]);
        }
        return ans;
    }
};
