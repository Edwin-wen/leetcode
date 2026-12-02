// clang-format off
// ============================================================================
// 2073. 买票需要的时间 - 方法一：一次遍历
// 【算法思路】
// 当第 k 个人买完最后一张票时，整个过程立刻结束，无需模拟队列循环。
// 对于排在第 k 个人前面（含第 k 人，即 i <= k）的人，每人最多能买 tickets[k] 张票；
// 对于排在第 k 个人后面（即 i > k）的人，在第 k 人买完最后一张票后他们无法再买，因此每人最多只能买 tickets[k] - 1 张票。
// 累加每个人的实际购票数 min(tickets[i], 上界) 即为总耗时。
// 【图示推演】
// 示例: tickets = [2, 3, 2], k = 2 (tickets[k] = 2)
// i = 0 <= k: min(2, 2) = 2
// i = 1 <= k: min(3, 2) = 2
// i = 2 <= k: min(2, 2) = 2
// 总时间 = 2 + 2 + 2 = 6
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为队伍长度，仅需一次遍历。
// 空间复杂度：O(1)，仅使用常数额外空间。
// ============================================================================
// clang-format on

class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        int ans = 0;
        // 遍历队伍，累加每个人在第 k 人买完票前的购票次数
        for (int i = 0; i < tickets.length; ++i) {
            // i <= k 上界为 tickets[k]，i > k 上界为 tickets[k] - 1
            ans += Math.min(tickets[i], i <= k ? tickets[k] : tickets[k] - 1);
        }
        return ans;
    }
}