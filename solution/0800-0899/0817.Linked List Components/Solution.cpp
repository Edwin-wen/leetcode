// clang-format off
// ============================================================================
// 817. 链表组件 - 方法一：哈希表 + 链表一次遍历
// 【题目描述】
// 给你一个链表的头节点 head，该链表包含唯一的整数值，以及一个整数数组 nums，它是链表值的一个子集。
//
// 返回列表 nums 中组件的个数，这里对组件的定义为：链表中一段最长连续结点的值（该值必须在列表 nums 中）构成的集合。
//
// 示例 1：
//
// [图示见题面]
//
// 输入: head = [0,1,2,3], nums = [0,1,3]
// 输出: 2
// 解释: 链表中,0 和 1 是相连接的，且 nums 中不包含 2，所以 [0, 1] 是 nums 的一个组件，同理 [3] 也是一个组件，故返回 2。
//
// 示例 2：
//
// [图示见题面]
//
// 输入: head = [0,1,2,3,4], nums = [0,3,1,4]
// 输出: 2
// 解释: 链表中，0 和 1 是相连接的，3 和 4 是相连接的，所以 [0, 1] 和 [3, 4] 是两个组件，故返回 2。
//
// 提示：
//
// - 链表中节点数为n
//
// - 1 <= n <= 10^4
//
// - 0 <= Node.val < n
//
// - Node.val 中所有值 不同
//
// - 1 <= nums.length <= n
//
// - 0 <= nums[i] < n
//
// - nums 中所有值 不同
//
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