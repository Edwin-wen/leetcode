// clang-format off
// ============================================================================
// 1686. 石子游戏 VI - 方法一：贪心 + 排序
//
// 【题目描述】
// Alice 和 Bob 轮流玩一个游戏，Alice 先手。
//
// 一堆石子里总共有 n 个石子，轮到某个玩家时，他可以 移出 一个石子并得到这个石子的价值。Alice 和 Bob 对石子价值有 不一样的的评判标准 。双方都知道对方的评判标准。
//
// 给你两个长度为 n 的整数数组 aliceValues 和 bobValues 。aliceValues[i] 和 bobValues[i] 分别表示 Alice 和 Bob 认为第 i 个石子的价值。
//
// 所有石子都被取完后，得分较高的人为胜者。如果两个玩家得分相同，那么为平局。两位玩家都会采用 最优策略 进行游戏。
//
// 请你推断游戏的结果，用如下的方式表示：
//
// - 如果 Alice 赢，返回 1 。
//
// - 如果 Bob 赢，返回 -1 。
//
// - 如果游戏平局，返回 0 。
//
// 示例 1：
//
// 输入：aliceValues = [1,3], bobValues = [2,1]
// 输出：1
// 解释：
// 如果 Alice 拿石子 1 （下标从 0开始），那么 Alice 可以得到 3 分。
// Bob 只能选择石子 0 ，得到 2 分。
// Alice 获胜。
//
// 示例 2：
//
// 输入：aliceValues = [1,2], bobValues = [3,1]
// 输出：0
// 解释：
// Alice 拿石子 0 ， Bob 拿石子 1 ，他们得分都为 1 分。
// 打平。
//
// 示例 3：
//
// 输入：aliceValues = [2,4,3], bobValues = [1,6,7]
// 输出：-1
// 解释：
// 不管 Alice 怎么操作，Bob 都可以得到比 Alice 更高的得分。
// 比方说，Alice 拿石子 1 ，Bob 拿石子 2 ， Alice 拿石子 0 ，Alice 会得到 6 分而 Bob 得分为 7 分。
// Bob 会获胜。
//
// 提示：
//
// - n == aliceValues.length == bobValues.length
//
// - 1
//
// - 1
//
// 【算法思路】
// 任选石子 i 时，Alice 拿则相对分差增加 aliceValues[i]，Bob 拿则相对分差减少 bobValues[i]，两者之差为 aliceValues[i] + bobValues[i]。
// 因此每个石子的综合价值为 a[i] + b[i]，双方最优策略都是优先拿综合价值最大的石子。
// 按 a[i] + b[i] 降序排序后，Alice 依次取偶数下标、Bob 取奇数下标，最后比较两人总分返回 1、-1 或 0。
//
// 【图示推演】
// 以 aliceValues = [1, 3], bobValues = [2, 1] 为例：
//   综合价值 (a+b, i)：[(3, 0), (4, 1)] -> 降序为 [(4, 1), (3, 0)]
//   k=0 (Alice 取 i=1)：a += 3 -> a = 3
//   k=1 (Bob 取 i=0)：b += 2 -> b = 2；a > b 返回 1
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，按综合价值排序耗时 O(n log n)。
// 空间复杂度：O(n)，存储综合价值与下标对。
// ============================================================================
// clang-format on

class Solution {
public:
    int stoneGameVI(vector<int>& aliceValues, vector<int>& bobValues) {
        vector<pair<int, int>> vals;
        int n = aliceValues.size();
        for (int i = 0; i < n; ++i) {
            // 记录每个石子的综合价值 a[i]+b[i] 及其原下标
            vals.emplace_back(aliceValues[i] + bobValues[i], i);
        }
        // 按综合价值从大到小排序
        sort(vals.rbegin(), vals.rend());
        int a = 0, b = 0;
        for (int k = 0; k < n; ++k) {
            int i = vals[k].second;
            // Alice 先手取偶数轮石子，Bob 取奇数轮石子
            if (k % 2 == 0) {
                a += aliceValues[i];
            } else {
                b += bobValues[i];
            }
        }
        if (a == b) {
            return 0;
        }
        return a > b ? 1 : -1;
    }
};