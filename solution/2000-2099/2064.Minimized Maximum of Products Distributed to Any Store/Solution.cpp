// clang-format off
// ============================================================================
// 2064. 分配给商店的最多商品的最小值 - 方法一：二分查找
// 【算法思路】
// 单店最多分配的商品数 x 具有单调性：若上限 x 可行，则任意更大的上限也一定可行。因此可在值域 [1, 10^5] 上二分查找最小的可行上限。
// 检验上限 mid 是否可行时，每种商品 v 至少需要 ceil(v / mid) = (v + mid - 1) / mid 间商店，累加所有种类所需商店总数 cnt，若 cnt <= n 则说明 mid 可行，收缩右边界 right = mid，否则收缩左边界 left = mid + 1。
// 【图示推演】
// 示例：n = 6, quantities = [11, 6]
//   mid = 2：ceil(11/2) + ceil(6/2) = 6 + 3 = 9 > 6 -> 不可行，left = 3
//   mid = 3：ceil(11/3) + ceil(6/3) = 4 + 2 = 6 <= 6 -> 可行，right = 3
// 二分收敛于 left = 3，即为最小化后的单店最大商品数。
// 【复杂度分析】
// 时间复杂度：O(m log M)，其中 m 为商品种类数，M = 10^5 为单种商品数量上界。
// 空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
public:
    int minimizedMaximum(int n, vector<int>& quantities) {
        int left = 1, right = 1e5;
        while (left < right) {
            // 二分枚举单间商店最多分配的商品数 mid
            int mid = (left + right) >> 1;
            int cnt = 0;
            for (int& v : quantities) {
                // 计算数量为 v 的商品按上限 mid 分配最少需要的商店数（向上取整）
                cnt += (v + mid - 1) / mid;
            }
            // 总需商店数不超过 n 说明 mid 可行，尝试更小上限
            if (cnt <= n) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }
};