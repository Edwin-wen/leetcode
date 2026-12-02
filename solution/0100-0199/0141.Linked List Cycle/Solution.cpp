// clang-format off
// ============================================================================
// 141. 环形链表 - 方法一：哈希表
//
// 【算法思路】
// 遍历链表并用哈希集合记录已访问过的节点指针（引用）。
// 若当前节点已存在于集合中，说明指针沿环回到了之前经过的节点，链表有环；
// 若指针顺利走到空节点（链表末尾），则说明链表无环。
//
// 【图示推演】
// 以 head = [3, 2, 0, -4], pos = 1 (即 -4 -> 2) 为例：
// step1: head=3,    set={}          -> 3 不在集合，加入 -> {3}
// step2: head=2,    set={3}         -> 2 不在集合，加入 -> {3, 2}
// step3: head=0,    set={3, 2}      -> 0 不在集合，加入 -> {3, 2, 0}
// step4: head=-4,   set={3, 2, 0}   -> -4 不在集合，加入 -> {3, 2, 0, -4}
// step5: head=2,    2 已在 set 中   -> 检测到重复节点，返回 true
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点最多访问并插入集合一次。
// 空间复杂度：O(n)，哈希集合最多存储链表中全部 n 个节点。
// ============================================================================
// clang-format on

/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     ListNode *next;
 *     ListNode(int x) : val(x), next(NULL) {}
 * };
 */
class Solution {
public:
    bool hasCycle(ListNode* head) {
        // 使用哈希集合按节点地址去重，判断节点是否被重复访问
        unordered_set<ListNode*> s;
        for (; head; head = head->next) {
            // 若当前节点指针已在集合中，说明通过环路回到了旧节点
            if (s.contains(head)) {
                return true;
            }
            // 首次经过该节点，将其地址记入集合后继续向后遍历
            s.insert(head);
        }
        return false;
    }
};