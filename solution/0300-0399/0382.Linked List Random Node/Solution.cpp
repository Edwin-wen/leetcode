// clang-format off
// ============================================================================
// 382. 链表随机节点 - 方法一：水塘抽样（Reservoir Sampling）
//
// 【算法思路】
// 面对长度未知或极大、且要求 O(1) 额外空间的链表随机抽样，采用水塘抽样算法：
// 从头到尾遍历链表，用计数器 n 记录当前已访问过的节点数（从 1 开始）。
// 当遍历到第 n 个节点时，在 [1, n] 中均匀随机生成一个整数 x：
// 若 x == n（发生概率为 1 / n），则将答案 ans 替换为当前节点的值；否则保留原有答案。
// 数学归纳可知，第 i 个节点最终留作答案的概率为 (1/i) * (1 - 1/(i+1)) * ... * (1 - 1/L) = 1 / L，各节点严格等概率。
//
// 【图示推演】
// 以链表 10 -> 20 -> 30 为例：
//   n=1 (节点10)：在 [1,1] 随机必得 1 == n -> ans = 10（选中概率 1）
//   n=2 (节点20)：在 [1,2] 随机以 1/2 概率替换 -> 10 和 20 各占 1/2
//   n=3 (节点30)：在 [1,3] 随机以 1/3 概率替换 -> 30 占 1/3，10 和 20 各占 (1/2)*(2/3) = 1/3。
//
// 【复杂度分析】
// 时间复杂度：初始化 O(1)，每次 getRandom 为 O(L)（L 为链表长度）；空间复杂度：O(1)。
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
    ListNode* head;

    Solution(ListNode* head) {
        this->head = head;
    }

    int getRandom() {
        int n = 0, ans = 0;
        for (ListNode* node = head; node != nullptr; node = node->next) {
            // 计数当前遍历到的节点序号 n（1-based）
            n += 1;
            // 生成 [1, n] 内的随机整数，以 1/n 的概率将蓄水池结果替换为当前节点值
            int x = 1 + rand() % n;
            // 命中概率 1/n 时更新选中的节点值 ans
            if (n == x) ans = node->val;
        }
        return ans;
    }
};

/**
 * Your Solution object will be instantiated and called as such:
 * Solution* obj = new Solution(head);
 * int param_1 = obj->getRandom();
 */