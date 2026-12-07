// clang-format off
// ============================================================================
// 589. N 叉树的前序遍历 - 方法一：递归
//
// 【题目描述】
// 给定一个 n 叉树的根节点 root ，返回 其节点值的 前序遍历 。
//
// n 叉树 在输入中按层序遍历进行序列化表示，每组子节点由空值 null 分隔（请参见示例）。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,null,3,2,4,null,5,6]
// 输出：[1,3,5,6,2,4]
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [1,null,2,3,4,5,null,null,6,7,null,8,null,9,10,null,null,11,null,12,null,13,null,null,14]
// 输出：[1,2,3,6,7,11,14,4,8,12,5,9,13,10]
//
// 提示：
//
// - 节点总数在范围 [0, 10^4]内
//
// - 0 <= Node.val <= 10^4
//
// - n 叉树的高度小于或等于 1000
//
// 进阶：递归法很简单，你可以使用迭代法完成此题吗?
//
// 【算法思路】
// N 叉树的前序遍历顺序为：先访问当前根节点，再从左到右依次递归遍历每棵子树。
// 若当前节点为空则直接返回；否则将当前节点值写入答案，并按 children 顺序递归。
//
// 【图示推演】
//         1
//       ╱ | ╲
//      3  2  4     访问顺序: 1 -> (3 -> 5 -> 6) -> 2 -> 4
//     ╱ ╲          结果: [1, 3, 5, 6, 2, 4]
//    5   6
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)（最坏树高为 n 的递归栈开销），其中 n 为节点数。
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
        vector<int> ans;
        function<void(Node*)> dfs = [&](Node* root) {
            // 递归基：遇到空指针直接返回
            if (!root) {
                return;
            }
            // 先将当前节点值加入前序序列
            ans.push_back(root->val);
            // 按从左到右顺序递归访问全部子节点
            for (auto& child : root->children) {
                dfs(child);
            }
        };
        dfs(root);
        return ans;
    }
};
