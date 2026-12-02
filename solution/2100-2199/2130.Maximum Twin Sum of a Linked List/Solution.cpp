// clang-format off
// ============================================================================
// 2130. 链表最大孪生和 - 方法一：模拟（数组转存）
// 【算法思路】
// 由于单链表不支持下标随机访问，先顺序遍历链表并将所有节点值存入数组中。
// 在长度为 n 的数组中，下标 i 与 n - 1 - i 互为孪生节点，遍历前一半下标 0 .. n/2 - 1，取 s[i] + s[n - 1 - i] 的最大值即可。
// 【图示推演】
// 以 head = [4, 2, 2, 3] 为例：
//   转存数组 s = [4, 2, 2, 3], n = 4
//   i = 0: s[0] + s[3] = 4 + 3 = 7
//   i = 1: s[1] + s[2] = 2 + 2 = 4 -> 最大孪生和为 7
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为链表的节点数。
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
    int pairSum(ListNode* head) {
        vector<int> s;
        // 顺序遍历链表，将所有节点值存入数组 s
        for (; head != nullptr; head = head->next) s.push_back(head->val);
        int ans = 0, n = s.size();
        // 枚举前一半下标，计算对称孪生节点值之和的最大值
        for (int i = 0; i < (n >> 1); ++i) ans = max(ans, s[i] + s[n - i - 1]);
        // 返回最大孪生和
        return ans;
    }
};