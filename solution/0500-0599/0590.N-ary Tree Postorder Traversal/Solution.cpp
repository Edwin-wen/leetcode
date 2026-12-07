// clang-format off
// ============================================================================
// 590. N 叉树的后序遍历 - 方法一：递归
//
// 【题目描述】
// 给定一个 n 叉树的根节点 root ，返回 其节点值的 后序遍历 。
//
// n 叉树 在输入中按层序遍历进行序列化表示，每组子节点由空值 null 分隔（请参见示例）。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,null,3,2,4,null,5,6]
// 输出：[5,6,3,2,4,1]
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [1,null,2,3,4,5,null,null,6,7,null,8,null,9,10,null,null,11,null,12,null,13,null,null,14]
// 输出：[2,6,14,11,7,3,12,8,4,13,9,10,5,1]
//
// 提示：
//
// - 节点总数在范围 [0, 10^4] 内
//
// - 0 <= Node.val <= 10^4
//
// - n 叉树的高度小于或等于 1000
//
// 进阶：递归法很简单，你可以使用迭代法完成此题吗?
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
