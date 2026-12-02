// clang-format off
// ============================================================================
// 1171. 从链表中删去总和值为零的连续节点 - 方法一：前缀和 + 哈希表
//
// 【算法思路】
// 引入哑节点 dummy 指向 head（这样可以从头部开始消去零和段），如果两处前缀和相同，则中间夹着的连续节点和必为 0。
// 第一遍遍历链表，用哈希表 last 记录每个前缀和 s 最后一次出现的节点指针（后出现覆盖先出现）。
// 第二遍从 dummy 出发再次累加前缀和 s，直接将 cur.next 指向 last[s].next，一次性跳过中间和为 0 的所有连续节点。
//
// 【图示推演】
// head = [1, 2, -3, 3, 1]，加上 dummy(0) 后序列为 [0, 1, 2, -3, 3, 1]
// 第一遍扫描前缀和: 0@dummy, 1@node1, 3@node2, 0@node(-3), 3@node3, 4@node1
//   last = {0: node(-3), 1: node1, 3: node3, 4: node1}
// 第二遍扫描:
//   cur=dummy, s=0 -> dummy.next = last[0].next = node3 (跳过 1,2,-3)
//   cur=node3, s=3 -> node3.next = last[3].next = node1
//   cur=node1, s=4 -> node1.next = null -> 结果 [3, 1]
//
// 【复杂度分析】
// 时间复杂度 O(n)，链表仅需两次线性遍历；空间复杂度 O(n)，哈希表存储最多 n+1 个前缀和。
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
    ListNode* removeZeroSumSublists(ListNode* head) {
        // 创建哑节点统一处理包含头节点的零和子链表
        ListNode* dummy = new ListNode(0, head);
        unordered_map<int, ListNode*> last;
        ListNode* cur = dummy;
        int s = 0;
        // 第一遍扫描：记录每个前缀和最后一次出现的节点指针
        while (cur) {
            s += cur->val;
            last[s] = cur;
            cur = cur->next;
        }
        s = 0;
        cur = dummy;
        // 第二遍扫描：将当前节点直接接到相同前缀和最后节点的后继，跳过零和区间
        while (cur) {
            s += cur->val;
            cur->next = last[s]->next;
            cur = cur->next;
        }
        return dummy->next;
    }
};