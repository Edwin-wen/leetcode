// clang-format off
// ============================================================================
// 3062. 链表游戏的获胜者 - 方法一：模拟
//
// 【算法思路】
// 链表长度为偶数，每两个相邻节点构成一对 (偶数位节点 a, 奇数位节点 b)。
// 从头节点开始以步长为 2（head = head.next.next）遍历链表：
// 若 a < b 则奇数队 odd 加 1 分；若 a > b 则偶数队 even 加 1 分。
// 遍历完成后比较 odd 与 even 的大小，分别返回 「Odd」、「Even」 或 「Tie」。
//
// 【图示推演】
// 以 head = [2, 5, 4, 7, 20, 5] 为例：
//   第 1 对 (2, 5) : 2 < 5  -> odd = 1, even = 0
//   第 2 对 (4, 7) : 4 < 7  -> odd = 2, even = 0
//   第 3 对 (20, 5): 20 > 5 -> odd = 2, even = 1
// odd(2) > even(1)，返回 「Odd」。
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为链表长度，单次遍历所有节点。
// 空间复杂度：O(1)，仅使用常数额外变量。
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
    string gameResult(ListNode* head) {
        int odd = 0, even = 0;
        // 每次前进两步，逐对处理 (偶数位节点, 奇数位节点)
        for (; head != nullptr; head = head->next->next) {
            int a = head->val;
            int b = head->next->val;
            // 比较当前对两节点值，为较大方所在队伍加分
            odd += a < b;
            even += a > b;
        }
        // 根据最终得分比较结果返回获胜队伍或平局
        if (odd > even) {
            return "Odd";
        }
        if (odd < even) {
            return "Even";
        }
        return "Tie";
    }
};