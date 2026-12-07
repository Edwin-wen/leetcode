// clang-format off
// ============================================================================
// 86. 分隔链表：模拟
//
// 【题目描述】
// 给你一个链表的头节点 head 和一个特定值 x ，请你对链表进行分隔，使得所有 小于 x 的节点都出现在 大于或等于 x 的节点之前。
//
// 你应当 保留 两个分区中每个节点的初始相对位置。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：head = [1,4,3,2,5,2], x = 3
// 输出：[1,2,2,4,3,5]
//
// 示例 2：
//
// 输入：head = [2,1], x = 2
// 输出：[1,2]
//
// 提示：
//
// - 链表中节点的数目在范围 [0, 200] 内
//
// - -100
//
// - -200
//
// 【算法思路】
// 维护两条带虚拟头节点的临时链表：l 专门收集节点值严格小于 x 的节点，r 专门收集节点值大于或等于 x 的节点，并分别用尾指针 tl 和 tr 追踪两条链的末尾。
// 顺序遍历原链表，将每个节点依次挂到对应链表尾部，从而天然保持两分区内节点的初始相对顺序。遍历结束后务必将 tr.next 置空以防止成环，再将 tl.next 接到 r.next 完成拼接。
//
// 【图示推演】
// 示例：head = [1, 4, 3, 2, 5, 2], x = 3
// 依次分流节点到 l 链与 r 链：
//   l 链 (val < 3):  dummy_l -> 1 -> 2 -> 2
//   r 链 (val >= 3): dummy_r -> 4 -> 3 -> 5
// 置空大链尾部：5.next = null（断开源先可能指向 2 的指针，防止成环）
// 拼接两链：    2.next = dummy_r.next (4)
// 最终结果：    1 -> 2 -> 2 -> 4 -> 3 -> 5
//
// 【复杂度分析】
// 时间复杂度：O(n)，仅需顺序遍历链表一次；空间复杂度：O(1)，仅复用原有节点。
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
    ListNode* partition(ListNode* head, int x) {
        // 分别创建小值链表头 l 与大值链表头 r 的虚拟头节点
        ListNode* l = new ListNode();
        ListNode* r = new ListNode();
        ListNode* tl = l;
        ListNode* tr = r;
        for (; head; head = head->next) {
            // 按 val < x 分流到 tl 或 tr 尾部，维持分区内相对顺序不变
            if (head->val < x) {
                tl->next = head;
                tl = tl->next;
            } else {
                tr->next = head;
                tr = tr->next;
            }
        }
        // 将大值链末尾置空，避免原节点残留 next 指针导致链表成环
        tr->next = nullptr;
        // 把大值链有效节点接到小值链尾部
        tl->next = r->next;
        return l->next;
    }
};
