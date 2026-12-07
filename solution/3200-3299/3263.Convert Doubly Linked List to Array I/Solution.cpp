// clang-format off
// ============================================================================
// 3263. 将双链表转换为数组 I - 方法一：直接遍历
// 【算法思路】
// 题目已给出双向链表的头节点 head，只需沿 next 指针从头到尾顺序遍历链表，无需使用 prev 指针。
// 每次将当前节点的值追加到结果数组 ans 中，直至指针为空后返回 ans。
// 【图示推演】
// 以 head = 1 <-> 2 <-> 3 <-> 4 为例：
// head=1 -> ans=[1] -> head=2 -> ans=[1,2]
// head=3 -> ans=[1,2,3] -> head=4 -> ans=[1,2,3,4]
// head=null -> 循环结束，返回 [1, 2, 3, 4]。
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(1)（不计返回数组），其中 n 为链表长度。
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
    vector<int> toArray(Node* head) {
        // 初始化结果数组存放链表节点值
        vector<int> ans;
        // 沿 next 指针依次向后遍历双链表
        for (; head; head = head->next) {
            // 将当前节点值追加到答案数组
            ans.push_back(head->val);
        }
        return ans;
    }
};
