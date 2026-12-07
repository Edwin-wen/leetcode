// clang-format off
// ============================================================================
// 3789. 采购的最小花费 - 方法一：分情况讨论
// 【算法思路】
// 由于花费关于捆绑物品（类型 3）的购买数量呈分段线性函数，最优解只可能出现在三个端点处：
// 1. 全部单独购买（买 0 个类型 3）：a = need1 * cost1 + need2 * cost2；
// 2. 全部用类型 3 覆盖（买 max(need1, need2) 个类型 3）：b = costBoth * max(need1, need2)；
// 3. 先买 mn = min(need1, need2) 个类型 3 抵消共同需求，再用单品补足剩余需求：c = costBoth * mn + (need1 - mn) * cost1 + (need2 - mn) * cost2。
// 取三者最小值即为答案。
// 【图示推演】
// 以 cost1 = 3, cost2 = 2, costBoth = 1, need1 = 3, need2 = 2 为例：
// 方案 a（全单品）: 3*3 + 2*2 = 13
// 方案 b（全捆绑）: 1 * max(3, 2) = 3
// 方案 c（先买 mn=2 个捆绑再补 1 个类型 1）: 1*2 + 1*3 + 0*2 = 5
// 最小总花费 = min(13, 3, 5) = 3
// 【复杂度分析】
// 时间复杂度：O(1)，仅执行常数次算术运算。
// 空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
    public long minimumCost(int cost1, int cost2, int costBoth, int need1, int need2) {
        // 计算全买单品与全买捆绑两种端点方案的花费
        long a = (long) need1 * cost1 + (long) need2 * cost2;
        long b = (long) costBoth * Math.max(need1, need2);
        int mn = Math.min(need1, need2);
        // 计算混合方案：先买 min(need1, need2) 个捆绑，再补差额单品
        long c = (long) costBoth * mn + (long) (need1 - mn) * cost1 + (long) (need2 - mn) * cost2;
        return Math.min(a, Math.min(b, c));
    }
}
