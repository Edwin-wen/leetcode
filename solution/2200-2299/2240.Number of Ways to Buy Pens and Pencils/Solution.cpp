// clang-format off
// ============================================================================
// 2240. 买钢笔和铅笔的方案数 - 方法一：枚举
// 【算法思路】
// 枚举购买钢笔的数量 x，其合法取值范围为 [0, floor(total / cost1)]。
// 当钢笔数量固定为 x 时，剩余钱数为 total - x * cost1，可购买的铅笔数量可以是 0 到 floor((total - x * cost1) / cost2) 中的任意整数。
// 因此当前 x 对应的方案数为 floor((total - x * cost1) / cost2) + 1，累加所有 x 的贡献即可。
// 【图示推演】
// 以 total = 20, cost1 = 10, cost2 = 5 为例：
// x = 0 支钢笔：余 20 元 -> 可买 0~4 支铅笔，共 20/5 + 1 = 5 种
// x = 1 支钢笔：余 10 元 -> 可买 0~2 支铅笔，共 10/5 + 1 = 3 种
// x = 2 支钢笔：余  0 元 -> 可买 0 支铅笔，  共  0/5 + 1 = 1 种
// 总方案数 = 5 + 3 + 1 = 9。
// 【复杂度分析】
// 时间复杂度：O(total / cost1)，枚举所有可能的钢笔数量。
// 空间复杂度：O(1)，仅使用常数级额外变量。
// ============================================================================
// clang-format on

class Solution {
public:
    long long waysToBuyPensPencils(int total, int cost1, int cost2) {
        long long ans = 0;
        // 枚举购买钢笔的数量 x
        for (int x = 0; x <= total / cost1; ++x) {
            // 剩余金额可购买 0 到 (total - x * cost1) / cost2 支铅笔，共 y 种方案
            int y = (total - x * cost1) / cost2 + 1;
            ans += y;
        }
        return ans;
    }
};