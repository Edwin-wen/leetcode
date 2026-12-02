// clang-format off
// ============================================================================
// 2226. 每个小孩最多能分到多少糖果 - 方法一：二分查找
// 【算法思路】
// 若每个小孩能分到 v 颗糖果，则必然也能分到任意小于 v 的数量，可行性关于 v 具有单调性，可二分答案。
// 二分区间为 [0, max(candies)]：对于候选值 mid，每堆糖果 x 可切出 floor(x / mid) 份。
// 若总份数 cnt >= k 说明 mid 可行，向右收缩 l = mid；否则不可行，向左收缩 r = mid - 1。
// 【图示推演】
// 以 candies = [5, 8, 6], k = 3 为例，初始 l = 0, r = 8：
// mid = 4: cnt = 5/4 + 8/4 + 6/4 = 1 + 2 + 1 = 4 >= 3 -> 可行，l = 4
// mid = 6: cnt = 5/6 + 8/6 + 6/6 = 0 + 1 + 1 = 2 < 3  -> 不可行，r = 5
// mid = 5: cnt = 5/5 + 8/5 + 6/5 = 1 + 1 + 1 = 3 >= 3 -> 可行，l = 5
// l == r == 5，返回最大糖果数 5。
// 【复杂度分析】
// 时间复杂度：O(n log M)，其中 n 为 candies 长度，M 为数组最大值。
// 空间复杂度：O(1)，仅使用常数级额外变量。
// ============================================================================
// clang-format on

class Solution {
public:
    int maximumCandies(vector<int>& candies, long long k) {
        int l = 0, r = ranges::max(candies);
        while (l < r) {
            // 向上取整计算中点，避免 l = mid 时陷入死循环
            int mid = (l + r + 1) >> 1;
            long long cnt = 0;
            for (int x : candies) {
                // 统计每堆糖果按 mid 切分能得到的总份数
                cnt += x / mid;
            }
            // 总份数不少于 k 时说明 mid 可行，尝试更大的值
            if (cnt >= k) {
                l = mid;
            } else {
                r = mid - 1;
            }
        }
        return l;
    }
};
