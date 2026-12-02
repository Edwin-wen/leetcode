// clang-format off
// ============================================================================
// 2279. 装满石头的背包的最大数量 - 方法一：排序 + 贪心
//
// 【算法思路】
// 每个背包距离装满还需要的石头数为缺口 d[i] = capacity[i] - rocks[i]（可原地存回 capacity）。
// 为使装满的背包数量最多，贪心地优先填补缺口最小的背包：将缺口数组升序排序后依次扣除 additionalRocks，一旦剩余石头不足以填满当前背包即返回已装满个数 i。
//
// 【图示推演】
// 以 capacity = [2,3,4,5], rocks = [1,2,4,4], additionalRocks = 2 为例：
//   计算缺口：[1, 1, 0, 1] -> 排序后：[0, 1, 1, 1]
//   i=0 (缺口 0): 剩余石头 2 - 0 = 2
//   i=1 (缺口 1): 剩余石头 2 - 1 = 1
//   i=2 (缺口 1): 剩余石头 1 - 1 = 0
//   i=3 (缺口 1): 剩余石头 0 - 1 = -1 < 0 -> 返回 3
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，主要为对缺口数组排序的开销，其中 n 为背包数量。
// 空间复杂度：O(log n)，为排序所需的栈空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int maximumBags(vector<int>& capacity, vector<int>& rocks, int additionalRocks) {
        int n = rocks.size();
        for (int i = 0; i < n; ++i) {
            // 原地计算每个背包距离装满所需的石头缺口
            capacity[i] -= rocks[i];
        }
        // 按缺口从小到大排序，优先填满所需石头最少的背包
        ranges::sort(capacity);
        for (int i = 0; i < n; ++i) {
            additionalRocks -= capacity[i];
            // 额外石头耗尽无法填满当前背包时，已装满 i 个
            if (additionalRocks < 0) {
                return i;
            }
        }
        return n;
    }
};
