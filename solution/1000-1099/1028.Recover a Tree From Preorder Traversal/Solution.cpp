// clang-format off
// ============================================================================
// 1028. 从先序遍历还原二叉树 - 方法一：栈模拟先序遍历
//
// 【算法思路】
// 先序遍历中，深度为 depth 的新节点其父节点必然是最近访问过的、深度为 depth - 1 的节点。用栈维护当前从根到最新节点的路径，栈大小恰好等于当前路径上节点的下一个深度。
// 从左到右解析连续的短横线数量作为 depth、连续数字作为节点值 num；若栈大小大于 depth 则不断弹栈直至栈顶为父节点，按先左后右挂载新节点后将其入栈，最终栈底即为根节点。
//
// 【图示推演】
// 示例：S = 「1-2--3--4-5」
// 解析 (d=0,v=1): 栈=[1]
// 解析 (d=1,v=2): 挂 1.left -> 栈=[1,2]
// 解析 (d=2,v=3): 挂 2.left -> 栈=[1,2,3]
// 解析 (d=2,v=4): 弹 3，挂 2.right -> 栈=[1,2,4]
// 解析 (d=1,v=5): 弹 4,2，挂 1.right -> 栈=[1,5]
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为字符串长度，每个字符扫描一次，每个节点最多入栈出栈一次。
// - 空间复杂度：O(h)，其中 h 为二叉树高度，栈中最多同时保存 h + 1 个节点。
// ============================================================================
// clang-format on

/**
 * Definition for a binary tree node.
 * struct TreeNode {
 *     int val;
 *     TreeNode *left;
 *     TreeNode *right;
 *     TreeNode(int x) : val(x), left(NULL), right(NULL) {}
 * };
 */
class Solution {
public:
    TreeNode* recoverFromPreorder(string S) {
        stack<TreeNode*> st;
        int depth = 0;
        int num = 0;
        for (int i = 0; i < S.length(); ++i) {
            if (S[i] == '-') {
                depth++;
            } else {
                num = 10 * num + S[i] - '0';
            }
            // 到达字符串末尾或数字结束边界时，构建并挂载当前节点
            if (i + 1 >= S.length() || (isdigit(S[i]) && S[i + 1] == '-')) {
                TreeNode* newNode = new TreeNode(num);
                // 弹出深度不小于 depth 的节点，使栈顶恰好为父节点
                while (st.size() > depth) {
                    st.pop();
                }
                if (!st.empty()) {
                    // 题目保证单子节点必为左子节点，优先挂载到左子树
                    if (st.top()->left == nullptr) {
                        st.top()->left = newNode;
                    } else {
                        st.top()->right = newNode;
                    }
                }
                st.push(newNode);
                depth = 0;
                num = 0;
            }
        }
        TreeNode* res;
        // 依次弹栈直至取得栈底的根节点
        while (!st.empty()) {
            res = st.top();
            st.pop();
        }
        return res;
    }
};