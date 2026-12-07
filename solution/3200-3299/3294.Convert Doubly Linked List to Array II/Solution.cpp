// clang-format off
// ============================================================================
// 3294. 将双链表转换为数组 II - 方法一：遍历链表
// 【题目描述】
// 给定一个 双链表 的 任意 node，其中的节点具有指向下一个节点的指针和上一个节点的指针。
//
// 返回一个 按顺序 包含链表中元素的整数数组。
//
// 示例 1：
//
// 输入：head = [1,2,3,4,5], node = 5
//
// 输出：[1,2,3,4,5]
//
// 示例 2：
//
// 输入：head = [4,5,6,7,8], node = 8
//
// 输出：[4,5,6,7,8]
//
// 提示：
//
// - 给定列表中的节点数在范围 [1, 500] 内。
//
// - 1 <= Node.val <= 1000
//
// - 所有节点的 Node.val 互不相同。
//
// 【算法思路】
// 题目给出的是双向链表中的任意一个节点，因此无法直接确定表头位置。
// 先沿着 prev 指针不断向前移动直到前驱为空（即到达链表头节点），再从头节点沿着 next 指针向后遍历，依次收集节点值到结果数组中。
// 【图示推演】
// 1 <-> 2 <-> 3 <-> 4 <-> 5, 给定 node = 5
// 步骤1 (沿 prev 回溯): 5 -> 4 -> 3 -> 2 -> 1 (到达头节点)
// 步骤2 (沿 next 收集): 1 -> 2 -> 3 -> 4 -> 5
// 输出数组: [1, 2, 3, 4, 5]
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为双向链表的节点数，最多向前和向后各遍历一次。
// 空间复杂度：O(1)，除返回结果数组外仅使用常数额外空间。
// ============================================================================
// clang-format on

/**
 * Definition for doubly-linked list.
 * class Node {
 *     int val;
 *     Node* prev;
 *     Node* next;
 *     Node() : val(0), next(nullptr), prev(nullptr) {}
 *     Node(int x) : val(x), next(nullptr), prev(nullptr) {}
 *     Node(int x, Node *prev, Node *next) : val(x), next(next), prev(prev) {}
 * };
 */
class Solution {
public:
    vector<int> toArray(Node* node) {
        // 沿 prev 指针一路回溯至双向链表的头节点
        while (node && node->prev) {
            node = node->prev;
        }
        vector<int> ans;
        // 从头节点开始沿 next 指针依次遍历
        for (; node; node = node->next) {
            // 将当前节点的值加入结果数组
            ans.push_back(node->val);
        }
        return ans;
    }
};
