// clang-format off
// ============================================================================
// 3789. 采购的最小花费 - 方法一：分情况讨论
// 【题目描述】
// 给你五个整数 cost1, cost2, costBoth, need1 和 need2。
//
// 有三种类型的物品可以购买：
//
// - 类型 1 的物品花费 cost1，并仅满足类型 1 的需求 1 个单位。
//
// - 类型 2 的物品花费 cost2，并仅满足类型 2 的需求 1 个单位。
//
// - 类型 3 的物品花费 costBoth，同时满足类型 1 和类型 2 的需求各 1 个单位。
//
// 你需要购买足够的物品，使得：
//
// - 满足类型 1 的总需求 至少 为 need1。
//
// - 满足类型 2 的总需求 至少 为 need2。
//
// 返回满足这些需求的 最小 可能总花费。
//
// 示例 1：
//
// 输入： cost1 = 3, cost2 = 2, costBoth = 1, need1 = 3, need2 = 2
//
// 输出： 3
//
// 解释：
//
// 购买 3 个类型 3 的物品，总花费为 3 * 1 = 3，此时类型 1 的总需求满足 3（>= need1 = 3），类型 2 的总需求满足 3（>= need2 = 2）。
//
// 任何其他有效的购买方案都会花费更多，因此最小总花费为 3。
//
// 示例 2：
//
// 输入： cost1 = 5, cost2 = 4, costBoth = 15, need1 = 2, need2 = 3
//
// 输出： 22
//
// 解释：
//
// 购买 need1 = 2 个类型 1 的物品和 need2 = 3 个类型 2 的物品，总花费为 2 * 5 + 3 * 4 = 10 + 12 = 22。
//
// 任何其他有效的购买方案都会花费更多，因此最小总花费为 22。
//
// 示例 3：
//
// 输入： cost1 = 5, cost2 = 4, costBoth = 15, need1 = 0, need2 = 0
//
// 输出： 0
//
// 解释：
//
// 由于不需要任何物品（need1 = need2 = 0），因此无需购买，总花费为 0。
//
// 提示：
//
// - 1 <= cost1, cost2, costBoth <= 10^6
//
// - 0 <= need1, need2 <= 10^9
//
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
public:
    long long minimumCost(int cost1, int cost2, int costBoth, int need1, int need2) {
        // 方案 a：全部购买单品；方案 b：全部购买捆绑物品
        long long a = 1LL * need1 * cost1 + 1LL * need2 * cost2;
        long long b = 1LL * costBoth * max(need1, need2);
        int mn = min(need1, need2);
        // 方案 c：先买 min(need1, need2) 个捆绑物品，剩余用单品补齐
        long long c = 1LL * costBoth * mn
            + 1LL * (need1 - mn) * cost1
            + 1LL * (need2 - mn) * cost2;
        return min({a, b, c});
    }
};
