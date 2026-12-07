// clang-format off
// ============================================================================
// 3814. 预算下的最大总容量 - 方法一：排序 + 有序集合
// 【题目描述】
// 给你两个长度为 n 的整数数组 costs 和 capacity，其中 costs[i] 表示第 i 台机器的购买成本，capacity[i] 表示其性能容量。
//
// 同时，给定一个整数 budget。
//
// 你可以选择 最多两台不同的机器，使得所选机器的 总成本 严格小于 budget。
//
// 返回可以实现的 最大总容量。
//
// 示例 1：
//
// 输入: costs = [4,8,5,3], capacity = [1,5,2,7], budget = 8
//
// 输出: 8
//
// 解释:
//
// - 选择两台机器，分别为 costs[0] = 4 和 costs[3] = 3。
//
// - 总成本为 4 + 3 = 7，严格小于 budget = 8。
//
// - 最大总容量为 capacity[0] + capacity[3] = 1 + 7 = 8。
//
// 示例 2：
//
// 输入: costs = [3,5,7,4], capacity = [2,4,3,6], budget = 7
//
// 输出: 6
//
// 解释:
//
// - 选择一台机器，其 costs[3] = 4。
//
// - 总成本为 4，严格小于 budget = 7。
//
// - 最大总容量为 capacity[3] = 6。
//
// 示例 3：
//
// 输入: costs = [2,2,2], capacity = [3,5,4], budget = 5
//
// 输出: 9
//
// 解释:
//
// - 选择两台机器，分别为 costs[1] = 2 和 costs[2] = 2。
//
// - 总成本为 2 + 2 = 4，严格小于 budget = 5。
//
// - 最大总容量为 capacity[1] + capacity[2] = 5 + 4 = 9。
//
// 提示：
//
// - 1 <= n == costs.length == capacity.length <= 10^5
//
// - 1 <= costs[i], capacity[i] <= 10^5
//
// - 1 <= budget <= 2 * 10^5
//
// 【算法思路】
// 先过滤掉单台成本不低于 budget 的机器（永远无法选择），将剩余机器按成本升序排序；若为空直接返回 0，否则用单台最大容量初始化答案 ans。
// 用有序集合 remain 维护当前仍可与左指针 i 配对的所有机器容量，左指针 i 从小到大遍历、右指针 j 从大到小收缩。
// 每轮先将当前机器 i 从 remain 中移除（避免自己配自己），再不断移除满足 cost[i] + cost[j] >= budget 的右侧机器 j；若 remain 非空，则用 capacity[i] + max(remain) 更新 ans。
// 【图示推演】
// 示例：costs = [4, 8, 5, 3], capacity = [1, 5, 2, 7], budget = 8
// 过滤并按成本排序：arr = [(3,7), (4,1), (5,2)]，初始 ans = 7，remain = {(7,0),(2,2),(1,1)}
//   i=0 (3,7): 移除 (7,0)；j=2 (5,2) 满足 3+5>=8 移除 (2,2)，j=1 (4,1) 满足 3+4<8 -> ans=max(7, 7+1)=8
//   i=1 (4,1): i < j 不成立，循环结束 -> 返回 ans = 8
// 【复杂度分析】
// 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为机器数量。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxCapacity(vector<int>& costs, vector<int>& capacity, int budget) {
        vector<pair<int, int>> arr;
        for (int k = 0; k < costs.size(); k++) {
            int a = costs[k], b = capacity[k];
            // 过滤掉单台成本不小于 budget 的不可选机器
            if (a < budget) {
                arr.emplace_back(a, b);
            }
        }
        if (arr.empty()) {
            return 0;
        }
        sort(arr.begin(), arr.end());
        multiset<pair<int, int>> remain;
        for (int i = 0; i < arr.size(); i++) {
            remain.insert({arr[i].second, i});
        }
        int i = 0, j = arr.size() - 1;
        // 先以单台机器的最大容量初始化答案
        int ans = prev(remain.end())->first;
        while (i < j) {
            // 将当前左指针机器移出候选集合，防止重复选择同一台机器
            remain.erase(remain.find({arr[i].second, i}));
            // 右指针向左收缩，移除与机器 i 总成本达到或超过 budget 的机器
            while (i < j && arr[i].first + arr[j].first >= budget) {
                remain.erase(remain.find({arr[j].second, j}));
                j--;
            }
            if (!remain.empty()) {
                // 取候选集合中的最大容量与当前机器容量相加，更新最优解
                ans = max(ans, arr[i].second + prev(remain.end())->first);
            }
            i++;
        }
        return ans;
    }
};
