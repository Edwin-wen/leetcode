// clang-format off
// ============================================================================
// 3562. 折扣价交易股票的最大利润 - 方法一：树形动态规划
// 【题目描述】
// 给你一个整数 n，表示公司中员工的数量。每位员工都分配了一个从 1 到 n 的唯一 ID ，其中员工 1 是 CEO，是每一个员工的直接或间接上司。另给你两个下标从 1 开始的整数数组 present 和 future，两个数组的长度均为 n，具体定义如下：
//
// - present[i] 表示第 i 位员工今天可以购买股票的 当前价格 。
//
// - future[i] 表示第 i 位员工明天可以卖出股票的 预期价格 。
//
// 公司的层级关系由二维整数数组 hierarchy 表示，其中 hierarchy[i] = [u_i, v_i] 表示员工 u_i 是员工 v_i 的直属上司。
//
// 此外，再给你一个整数 budget，表示可用于投资的总预算。
//
// 公司有一项折扣政策：如果某位员工的直属上司购买了公司的股票，那么该员工可以以 半价 购买股票（即 floor(present[v] / 2)）。
//
// 请返回在不超过给定预算的情况下可以获得的 最大利润 。
//
// 注意：
//
// - 每只股票最多只能购买一次。
//
// - 不能使用股票未来的收益来增加投资预算，购买只能依赖于 budget。
//
// 示例 1：
//
// 输入： n = 2, present = [1,2], future = [4,3], hierarchy = [[1,2]], budget = 3
//
// 输出： 5
//
// 解释：
//
// [图示见题面]
//
// - 员工 1 以价格 1 购买股票，获得利润 4 - 1 = 3。
//
// - 由于员工 1 是员工 2 的直属上司，员工 2 可以以折扣价 floor(2 / 2) = 1 购买股票。
//
// - 员工 2 以价格 1 购买股票，获得利润 3 - 1 = 2。
//
// - 总购买成本为 1 + 1 = 2 <= budget，因此最大总利润为 3 + 2 = 5。
//
// 示例 2：
//
// 输入： n = 2, present = [3,4], future = [5,8], hierarchy = [[1,2]], budget = 4
//
// 输出： 4
//
// 解释：
//
// [图示见题面]
//
// - 员工 2 以价格 4 购买股票，获得利润 8 - 4 = 4。
//
// - 由于两位员工无法同时购买，最大利润为 4。
//
// 示例 3：
//
// 输入： n = 3, present = [4,6,8], future = [7,9,11], hierarchy = [[1,2],[1,3]], budget = 10
//
// 输出： 10
//
// 解释：
//
// [图示见题面]
//
// - 员工 1 以价格 4 购买股票，获得利润 7 - 4 = 3。
//
// - 员工 3 可获得折扣价 floor(8 / 2) = 4，获得利润 11 - 4 = 7。
//
// - 员工 1 和员工 3 的总购买成本为 4 + 4 = 8 <= budget，因此最大总利润为 3 + 7 = 10。
//
// 示例 4：
//
// 输入： n = 3, present = [5,2,3], future = [8,5,6], hierarchy = [[1,2],[2,3]], budget = 7
//
// 输出： 12
//
// 解释：
//
// [图示见题面]
//
// - 员工 1 以价格 5 购买股票，获得利润 8 - 5 = 3。
//
// - 员工 2 可获得折扣价 floor(2 / 2) = 1，获得利润 5 - 1 = 4。
//
// - 员工 3 可获得折扣价 floor(3 / 2) = 1，获得利润 6 - 1 = 5。
//
// - 总成本为 5 + 1 + 1 = 7 <= budget，因此最大总利润为 3 + 4 + 5 = 12。
//
// 提示：
//
// - 1 <= n <= 160
//
// - present.length, future.length == n
//
// - 1 <= present[i], future[i] <= 50
//
// - hierarchy.length == n - 1
//
// - hierarchy[i] == [u_i, v_i]
//
// - 1 <= u_i, v_i <= n
//
// - u_i != v_i
//
// - 1 <= budget <= 160
//
// - 没有重复的边。
//
// - 员工 1 是所有员工的直接或间接上司。
//
// - 输入的图 hierarchy 保证 无环 。
//
// 【算法思路】
// 公司层级构成以 1 为根的有向树，折扣仅取决于直属上司是否购买股票，且总预算不超过 budget，适合树形背包 DP。
// 定义 dfs(u) 返回二维数组 f[j][pre]，表示在以 u 为根的子树中、总预算不超过 j、且 u 的直属上司购买状态为 pre (0 未买，1 已买) 时的最大利润。
// 先用背包数组 nxt[j][pre] 依次合并所有子节点 v 的 DP 结果 fv（按预算 j 倒序枚举分配给子树 v 的预算 jv）；再决策节点 u 自身：不买时利润为 nxt[j][0]，购买时花费 cost = floor(present[u-1] / (pre + 1))、利润为 nxt[j - cost][1] + (future[u-1] - cost)，取两者较大值。最终答案为 dfs(1)[budget][0]。
// 【图示推演】
// 以 n = 2, present = [1, 2], future = [4, 3], hierarchy = [[1, 2]], budget = 3 为例：
// 1. 叶子节点 2：pre=0 时买需费 2 赚 1；pre=1 时半价买需费 1 赚 2 -> f2[1][1] = 2
// 2. 根节点 1 合并子树 2 得 nxt = f2；对于 pre=0, j=3：
//    不买 1：nxt[3][0] = 1；买 1 (cost=1, 赚 3)：nxt[3-1][1] + 3 = 2 + 3 = 5
// 3. 取较大值 dfs(1)[3][0] = 5
// 【复杂度分析】
// 时间复杂度：O(n * budget^2)，树上每个节点合并子节点背包耗时 O(budget^2)。
// 空间复杂度：O(n * budget)，递归栈及每层 DP 数组占用空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxProfit(int n, vector<int>& present, vector<int>& future, vector<vector<int>>& hierarchy, int budget) {
        vector<vector<int>> g(n + 1);
        for (auto& e : hierarchy) {
            g[e[0]].push_back(e[1]);
        }

        auto dfs = [&](const auto& dfs, int u) -> vector<array<int, 2>> {
            vector<array<int, 2>> nxt(budget + 1);
            for (int j = 0; j <= budget; j++) nxt[j] = {0, 0};

            for (int v : g[u]) {
                auto fv = dfs(dfs, v);
                // 树形背包合并：倒序枚举当前总预算 j 与分配给子节点 v 的预算 jv
                for (int j = budget; j >= 0; j--) {
                    for (int jv = 0; jv <= j; jv++) {
                        for (int pre = 0; pre < 2; pre++) {
                            int val = nxt[j - jv][pre] + fv[jv][pre];
                            if (val > nxt[j][pre]) {
                                nxt[j][pre] = val;
                            }
                        }
                    }
                }
            }

            vector<array<int, 2>> f(budget + 1);
            int price = future[u - 1];

            for (int j = 0; j <= budget; j++) {
                for (int pre = 0; pre < 2; pre++) {
                    // 根据直属上司是否购买（pre=0 原价，pre=1 半价）计算节点 u 的购股花费
                    int cost = present[u - 1] / (pre + 1);
                    if (j >= cost) {
                        // 在「不买 u（子节点按 pre=0）」与「买 u（子节点享折扣 pre=1）」中取最大利润
                        f[j][pre] = max(nxt[j][0], nxt[j - cost][1] + (price - cost));
                    } else {
                        f[j][pre] = nxt[j][0];
                    }
                }
            }

            return f;
        };

        // CEO 无上司，初始 pre = 0
        return dfs(dfs, 1)[budget][0];
    }
};
