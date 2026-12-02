// clang-format off
// ============================================================================
// 817. 链表组件 - 方法一：哈希表 + 链表一次遍历
// 【算法思路】
// 组件等价于链表中节点值全部属于 nums 的极大连续子段，因此只需将 nums 存入哈希集合，再从头到尾扫描一次链表统计极长连续段的个数。
// 实现上可通过双层循环跳过不在集合中的节点、对新遇到的连续段计数加一并滑过整段；也可使用布尔状态标记 inSet，在首次从集合外进入集合内时将组件数加一。
// 【图示推演】
// 示例：head = 0 -> 1 -> 2 -> 3 -> 4, nums = [0, 3, 1, 4]
//   集合 s = {0, 1, 3, 4}
//   扫描: [0 -> 1] (均在 s 中, 组件+1) -> 2 (不在 s, 跳过) -> [3 -> 4] (均在 s 中, 组件+1)
//   总组件数 = 2
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为链表节点数，建哈希集合与遍历链表均为线性时间。
// 空间复杂度：O(m)，其中 m 为数组 nums 的长度，用于存储哈希集合。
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
    int numComponents(ListNode* head, vector<int>& nums) {
        // 将 nums 存入哈希集合以便 O(1) 判断节点是否属于子集
        unordered_set<int> s(nums.begin(), nums.end());
        int ans = 0;
        while (head) {
            // 跳过不在集合中的连续节点
            while (head && !s.count(head->val)) head = head->next;
            ans += head != nullptr;
            // 滑过当前组件内的所有连续节点
            while (head && s.count(head->val)) head = head->next;
        }
        return ans;
    }
};