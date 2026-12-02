// clang-format off
// ============================================================================
// 589. N 叉树的前序遍历 - 方法一：递归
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
//
// 【语言实现说明】
// C 语言预先 malloc 固定容量 10000 的结果数组，并通过指针参数 *i 同步写入下标与返回大小。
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

void dfs(struct Node* root, int* ans, int* i) {
    // 空节点直接回溯
    if (!root) {
        return;
    }
    // 前序位置：先记录当前节点值并递增写入下标
    ans[(*i)++] = root->val;
    // 从左到右依次递归遍历各个子节点
    for (int j = 0; j < root->numChildren; j++) {
        dfs(root->children[j], ans, i);
    }
}

int* preorder(struct Node* root, int* returnSize) {
    int* ans = malloc(sizeof(int) * 10000);
    *returnSize = 0;
    dfs(root, ans, returnSize);
    return ans;
}
