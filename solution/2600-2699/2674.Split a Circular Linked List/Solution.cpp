// clang-format off
// ============================================================================
// 2674. 拆分循环链表 - 方法一：快慢指针
//
// 【题目描述】
// 现给定一个由正整数组成的 循环链表 list ，你的任务是将其拆分为 2 个 循环链表 ，使得第一个链表包含 list 前半部分 的节点（即 ceil(list.length / 2) 个节点），顺序与 list 中的顺序相同，而第二个链表包含 list 中 剩余 的节点，顺序也与 list 中的顺序相同。
//
// 返回一个长度为 2 的数组，其中第一个元素是表示 前半部分 链表的 循环链表 ，第二个元素是表示 后半部分 链表的 循环链表 。
//
// 循环链表 是一个普通的链表，唯一的区别是最后一个节点的下一个节点是头节点。
//
// 示例 1：
//
// 输入：nums = [1,5,7]
// 输出：[[1,5],[7]]
// 解释：初始链表有3个节点，因此前半部分是前两个元素，剩下的 1 个节点在后半部分。
//
// 示例 2：
//
// 输入：nums = [2,6,1,5]
// 输出：[[2,6],[1,5]]
// 解释：初始链表有4个节点，因此前半部分是前两个元素，剩下的 2 个节点在后半部分。
//
// 提示：
//
// - list 中的节点数范围为 [2, 10^5]
//
// - 0 <= Node.val <= 10^9
//
// - LastNode.next = FirstNode ，其中 LastNode 是链表的最后一个节点，FirstNode 是第一个节点。
//
// 【算法思路】
// 使用慢指针 a（每次走 1 步）和快指针 b（每次走 2 步）同时从头节点 list 出发，当 b.next == list 或 b.next.next == list 时停止，此时 a 恰好指向前半段（长度为 ceil(n/2)）的尾节点。
// 若链表长度为偶数，b 停在倒数第二个节点，需再前进一步到达尾节点；随后记录后半段头节点 list2 = a.next，将 b.next 指向 list2、a.next 指向 list，分别闭合为两个循环链表。
//
// 【图示推演】
// 示例：list = 1 -> 5 -> 7 -> (回到 1)
// 初始：a = 1, b = 1
// 第 1 轮：b.next(5) != 1 且 b.next.next(7) != 1 -> a = 5, b = 7
// 终止：b.next == 1，故 b 已是尾节点 7，a 是前半尾节点 5
// 拆分：list2 = a.next = 7；b.next = 7（自环）；a.next = 1（1->5->1）
//
// 【复杂度分析】
// - 时间复杂度：O(n)，快慢指针一次遍历定位中点与尾节点。
// - 空间复杂度：O(1)，仅使用常数个指针变量。
// ============================================================================
// clang-format on

/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     ListNode *next;
 *     ListNode() : val(0), next(nullptr) {}
 *     ListNode(int x) : val(x), next(nullptr) {}
 *     ListNode(int x, ListNode *next) : val(x), next(next) {}
 * };
 */
class Solution {
public:
    vector<ListNode*> splitCircularLinkedList(ListNode* list) {
        ListNode* a = list;
        ListNode* b = list;
        // 快慢指针同步前进，定位前半段尾节点 a 与末尾附近的 b
        while (b->next != list && b->next->next != list) {
            a = a->next;
            b = b->next->next;
        }
        // 偶数长度时 b 停在倒数第二节点，前进一步使其指向尾节点
        if (b->next != list) {
            b = b->next;
        }
        ListNode* list2 = a->next;
        // 后半段尾节点连向后半段头节点，前半段尾节点连回原头节点
        b->next = list2;
        a->next = list;
        return {list, list2};
    }
};