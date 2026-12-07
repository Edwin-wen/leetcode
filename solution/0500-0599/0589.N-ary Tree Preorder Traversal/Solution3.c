// clang-format off
// ============================================================================
// 589. N 叉树的前序遍历 - 方法三：显式栈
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
//
// 【语言实现说明】
// C 语言手动分配并维护指针栈数组 stk，遍历结束释放栈内存后返回结果数组。
// ============================================================================
// clang-format on

/**
 * Definition for a Node.
 * struct Node {
 *     int val;
 *     int numChildren;
 *     struct Node** children;
 * };
 */

/**
 * Note: The returned array must be malloced, assume caller calls free().
 */

int* preorder(struct Node* root, int* returnSize) {
    int* ans = malloc(sizeof(int) * 10000);
    *returnSize = 0;
    // 空树直接返回且 returnSize 为 0
    if (!root) {
        return ans;
    }
    struct Node** stk = malloc(sizeof(struct Node*) * 10000);
    int top = 0;
    stk[top++] = root;
    // 模拟栈循环弹出节点并写入结果
    while (top) {
        struct Node* node = stk[--top];
        ans[(*returnSize)++] = node->val;
        // 将当前节点的孩子按倒序压入显式栈
        for (int j = node->numChildren - 1; j >= 0; --j) {
            stk[top++] = node->children[j];
        }
    }
    free(stk);
    return ans;
}
