// clang-format off
// ============================================================================
// 1669. 合并两个链表 - 方法一：模拟
//
// 【题目描述】
// 给你两个链表 list1 和 list2 ，它们包含的元素分别为 n 个和 m 个。
//
// 请你将 list1 中下标从 a 到 b 的全部节点都删除，并将list2 接在被删除节点的位置。
//
// 下图中蓝色边和节点展示了操作后的结果：
//
// [图示见题面]
//
// 请你返回结果链表的头指针。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：list1 = [10,1,13,6,9,5], a = 3, b = 4, list2 = [1000000,1000001,1000002]
// 输出：[10,1,13,1000000,1000001,1000002,5]
// 解释：我们删除 list1 中下标为 3 和 4 的两个节点，并将 list2 接在该位置。上图中蓝色的边和节点为答案链表。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：list1 = [0,1,2,3,4,5,6], a = 2, b = 5, list2 = [1000000,1000001,1000002,1000003,1000004]
// 输出：[0,1,1000000,1000001,1000002,1000003,1000004,6]
// 解释：上图中蓝色的边和节点为答案链表。
//
// 提示：
//
// - 3 <= list1.length <= 10^4
//
// - 1 <= a <= b < list1.length - 1
//
// - 1 <= list2.length <= 10^4
//
// 【算法思路】
// 用两个指针 p、q 均从 list1 头节点出发：p 前进 a - 1 步停在下标 a 的前驱节点，q 前进 b 步停在下标 b 的节点。
// 将 p.next 指向 list2 的头节点，然后沿着 list2 走到尾节点，将其 next 指向 q.next。
// 最后将 q.next 置空以断开被删除区间，返回 list1。
//
// 【图示推演】
// 示例：list1 = [10, 1, 13, 6, 9, 5], a = 3, b = 4, list2 = [100, 101]
//   p 停在下标 2（值 13），q 停在下标 4（值 9）
//   13.next -> 100 -> 101，再将 101.next -> q.next（值 5）
//   结果链表：[10, 1, 13, 100, 101, 5]
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n、m 分别为 list1 和 list2 的长度。
// 空间复杂度：O(1)，仅原地修改链表指针。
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
    ListNode* mergeInBetween(ListNode* list1, int a, int b, ListNode* list2) {
        auto p = list1, q = list1;
        // p 移动至下标 a 的前驱节点，q 移动至下标 b 的节点
        while (--a) {
            p = p->next;
        }
        while (b--) {
            q = q->next;
        }
        // 将前驱节点 p 接入 list2 的头部并遍历至 list2 尾部
        p->next = list2;
        while (p->next) {
            p = p->next;
        }
        // 将 list2 尾部接入 q->next，并断开被删区间的尾指针
        p->next = q->next;
        q->next = nullptr;
        return list1;
    }
};