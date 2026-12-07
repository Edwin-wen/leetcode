// clang-format off
// ============================================================================
// 100. 相同的树 - 方法二：BFS
//
// 【题目描述】
// 给你两棵二叉树的根节点 p 和 q ，编写一个函数来检验这两棵树是否相同。
//
// 如果两个树在结构上相同，并且节点具有相同的值，则认为它们是相同的。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：p = [1,2,3], q = [1,2,3]
// 输出：true
//
// 示例 2：
//
// [图示见题面]
//
// 输入：p = [1,2], q = [1,null,2]
// 输出：false
//
// 示例 3：
//
// [图示见题面]
//
// 输入：p = [1,2,1], q = [1,1,2]
// 输出：false
//
// 提示：
//
// - 两棵树上的节点数目都在范围 [0, 100] 内
//
// - -10^4
//
// 【算法思路】
// 使用队列按层序同步遍历两棵二叉树。初始时校验根节点空与非空情况并将 p、q 入队。
// 每轮同步出队一对对应节点进行比较：首先检查节点值是否相等；其次检查左孩子和右孩子是否「同为空或同为非空」，若结构不对称直接返回 false；最后将成对存在的左右子节点同步入队，直至队列为空返回 true。
//
// 【图示推演】
// 示例：p = [1, 2, 3], q = [1, 2, 3]
// 1) 入队一对根 (1, 1) -> 值相等且均有左右孩子 -> 左右子成对入队
// 2) 出队 (2, 2) -> 值相等且均无孩子
// 3) 出队 (3, 3) -> 值相等且均无孩子
// 队列清空未发现差异，返回 true
//
// 【复杂度分析】
// 时间复杂度：O(min(m, n))；空间复杂度：O(min(m, n))，队列至多保存一层节点。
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
class Solution {
public:
    bool isSameTree(TreeNode* p, TreeNode* q) {
        if (p == q) return true;
        if (!p || !q) return false;
        queue<TreeNode*> q1{{p}};
        queue<TreeNode*> q2{{q}};
        while (!q1.empty() && !q2.empty()) {
            p = q1.front();
            q = q2.front();
            // 同步出队的一对节点值必须相等
            if (p->val != q->val) return false;
            q1.pop();
            q2.pop();
            TreeNode *la = p->left, *ra = p->right;
            TreeNode *lb = q->left, *rb = q->right;
            // 检查左右孩子存在性是否对称，防止左缺右不缺的结构错位
            if ((la && !lb) || (lb && !la)) return false;
            if ((ra && !rb) || (rb && !ra)) return false;
            // 将存在的左孩子成对加入各自队列（右孩子同理）
            if (la) {
                q1.push(la);
                q2.push(lb);
            }
            if (ra) {
                q1.push(ra);
                q2.push(rb);
            }
        }
        return true;
    }
};