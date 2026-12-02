// clang-format off
// ============================================================================
// 2483. 商店的最少代价 - 方法一：前缀增量枚举
// 【算法思路】
// 若商店在第 0 小时关门，所有 'Y' 都在关门期间到达，初始代价 cost 等于字符串中 'Y' 的总数，最小代价 mn = cost，最优时间 ans = 0。
// 随后将关门时间 j 从 1 依次推迟到 n：第 j-1 小时由关门变为开门，若该小时为 'N' 则开门无客代价 +1；若为 'Y' 则不再产生关门罚分代价 -1。
// 仅当新代价严格小于 mn 时才更新 mn 和 ans，从而保证返回最早的最优关门时间。
// 【图示推演】
// 示例: customers = 「YYNY」
// j=0: cost = 3 ('Y' 总数), mn = 3, ans = 0
// j=1 ('Y'): cost = 3 - 1 = 2 < 3 -> mn = 2, ans = 1
// j=2 ('Y'): cost = 2 - 1 = 1 < 2 -> mn = 1, ans = 2
// j=3 ('N'): cost = 1 + 1 = 2
// j=4 ('Y'): cost = 2 - 1 = 1 (不严格小于 mn=1，保持 ans=2)
// 最终返回 2。
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为字符串长度，两次线性扫描。
// 空间复杂度：O(1)，仅使用常数个整型变量。
// ============================================================================
// clang-format on

class Solution {
    public int bestClosingTime(String customers) {
        int n = customers.length();
        int ans = 0, cost = 0;
        for (int i = 0; i < n; i++) {
            if (customers.charAt(i) == 'Y') {
                // 统计 'Y' 总数作为第 0 小时关门的初始代价
                cost++;
            }
        }
        int mn = cost;
        for (int j = 1; j <= n; j++) {
            // 推迟关门一小时，按当前小时有无顾客更新代价
            cost += customers.charAt(j - 1) == 'N' ? 1 : -1;
            // 严格更优时更新最小代价与最早关门时间
            if (cost < mn) {
                ans = j;
                mn = cost;
            }
        }
        return ans;
    }
}
