// clang-format off
// ============================================================================
// 1774. 最接近目标价格的甜点成本 - 方法一：枚举子集和 + 排序 + 二分查找
//
// 【算法思路】
// 每种配料最多选 2 份，等价于有两份完全相同的配料数组，每份各自选 0 或 1 份。
// 先通过 DFS 枚举单份配料数组的所有子集和存入 arr 并排序（共 2^m 个）。
// 再枚举基料价格 x 与第一份配料子集和 y，在有序 arr 中二分查找最接近 target - x - y 的第二份配料和，检查相邻两个候选并按「差值更小、同差值成本更低」更新答案。
//
// 【图示推演】
// 以 baseCosts = [1, 7], toppingCosts = [3, 4], target = 10 为例：
//   单份配料子集和排序：arr = [0, 3, 4, 7]
//   枚举 x=7, y=0 -> 目标差值 10-7-0=3 -> 二分命中 arr[1]=3 -> 总成本 7+0+3=10, 差值 0
//   全局最优成本为 10
//
// 【复杂度分析】
// 时间复杂度：O(n * 2^m * m)，其中 n 为基料数，m 为配料种数。
// 空间复杂度：O(2^m)，用于存储单份配料的所有子集和。
// ============================================================================
// clang-format on

class Solution {
public:
    const int inf = INT_MAX;
    int closestCost(vector<int>& baseCosts, vector<int>& toppingCosts, int target) {
        vector<int> arr;
        function<void(int, int)> dfs = [&](int i, int t) {
            if (i >= toppingCosts.size()) {
                arr.push_back(t);
                return;
            }
            // DFS 枚举单份配料中每种配料「不选」或「选 1 份」的所有子集和
            dfs(i + 1, t);
            dfs(i + 1, t + toppingCosts[i]);
        };
        dfs(0, 0);
        sort(arr.begin(), arr.end());
        int d = inf, ans = inf;
        for (int x : baseCosts) {
            for (int y : arr) {
                // 在有序子集和 arr 中二分定位最接近 target - x - y 的第二份配料和
                int i = lower_bound(arr.begin(), arr.end(), target - x - y) - arr.begin();
                for (int j = i - 1; j < i + 1; ++j) {
                    if (j >= 0 && j < arr.size()) {
                        int t = abs(x + y + arr[j] - target);
                        // 优先取与 target 绝对差更小的方案，差值相同时取成本更低者
                        if (d > t || (d == t && ans > x + y + arr[j])) {
                            d = t;
                            ans = x + y + arr[j];
                        }
                    }
                }
            }
        }
        return ans;
    }
};