// clang-format off
// ============================================================================
// 2517. 礼盒的最大甜蜜度 - 方法一：贪心 + 二分查找
// 【算法思路】
// 甜蜜度具有单调性：如果甜蜜度 x 可以选出 k 类糖果，则任意小于 x 的甜蜜度也一定可行，因此可以对最大甜蜜度进行二分查找（上界为最大价格与最小价格之差）。
// 先将 price 升序排序，验证甜蜜度 x 是否可行（check(x)）时采用贪心策略：从左到右遍历，只要当前价格 cur 与上一个已选价格 pre 之差 cur - pre >= x，就立刻选取当前糖果并更新 pre = cur、cnt 加 1；最后判断 cnt >= k。
// 【图示推演】
// 以 price = [13, 5, 1, 8, 21, 2], k = 3 为例，排序后：[1, 2, 5, 8, 13, 21]，l=0, r=20：
//   check(10)：选 1 -> 选 13 -> (21-13=8 < 10) -> cnt=2 < 3 -> 不可行，r=9
//   check(8)： 选 1 -> 选 13 -> 选 21 -> cnt=3 >= 3 -> 可行，l=8
//   check(9)： 选 1 -> 选 13 -> cnt=2 < 3 -> 不可行，r=8
//   二分结束，返回最大甜蜜度 8。
// 【复杂度分析】
// 时间复杂度：O(n log n + n log M)，M 为最大价格差；空间复杂度：O(log n)（排序栈空间）。
// ============================================================================
// clang-format on

class Solution {
public:
    int maximumTastiness(vector<int>& price, int k) {
        // 升序排序，便于贪心选取满足最小差值的糖果
        sort(price.begin(), price.end());
        int l = 0, r = price.back() - price[0];
        auto check = [&](int x) -> bool {
            int cnt = 0, pre = -x;
            for (int& cur : price) {
                // 贪心：当前价格与上一个已选价格之差不小于 x 时立即选取
                if (cur - pre >= x) {
                    pre = cur;
                    ++cnt;
                }
            }
            return cnt >= k;
        };
        while (l < r) {
            // 二分上界（向上取整）查找最大的可行甜蜜度
            int mid = (l + r + 1) >> 1;
            if (check(mid)) {
                l = mid;
            } else {
                r = mid - 1;
            }
        }
        return l;
    }
};