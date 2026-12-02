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
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    private ListNode head;
    private Random random = new Random();

    public Solution(ListNode head) {
        this.head = head;
    }

    public int getRandom() {
        int ans = 0, n = 0;
        for (ListNode node = head; node != null; node = node.next) {
            // 记录当前处于第 n 个节点
            ++n;
            // 以 1/n 概率触发替换，保证遍历结束后所有节点被选概率均为 1/L
            int x = 1 + random.nextInt(n);
            if (n == x) {
                // 将水塘中的候选值更新为当前节点值
                ans = node.val;
            }
        }
        return ans;
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(head);
 * int param_1 = obj.getRandom();
 */