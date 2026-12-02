// clang-format off
// ============================================================================
// 1552. 两球之间的磁力 - 方法一：二分查找
// 【算法思路】
// 1. 任意两球间最小磁力 f 越大，能放入的球数越少，满足单调性，因此可对最小磁力二分。
// 2. 先将篮子位置升序排序，判定函数 count(f) 从左到右贪心放球：若当前篮子与上一球间距 >= f 则放入。
// 3. 在区间 [1, max(position)] 中二分寻找满足 count(f) >= m 的最大 f。
// 【图示推演】
// 以 position = [1, 2, 3, 4, 7], m = 3 为例：
//   排序后位置：1  2  3  4        7
//   l=1, r=7 -> mid=4：放 1, 7 -> 共 2 球 < 3 -> r=3
//   l=1, r=3 -> mid=2：放 1, 3, 7 -> 共 3 球 >= 3 -> l=2
//   l=2, r=3 -> mid=3：放 1, 4, 7 -> 共 3 球 >= 3 -> l=3，结束返回 3
// 【复杂度分析】
// 时间复杂度：O(n log n + n log M)，空间复杂度：O(log n)，其中 n 为篮子数，M 为最大坐标值。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxDistance(vector<int>& position, int m) {
        // 升序排序，便于从左到右贪心放球
        ranges::sort(position);
        int l = 1, r = position.back();
        auto count = [&](int f) {
            int prev = position[0];
            int cnt = 1;
            for (int& curr : position) {
                // 当前篮子与上一球间距不少于 f 时贪心放置
                if (curr - prev >= f) {
                    prev = curr;
                    cnt++;
                }
            }
            return cnt;
        };
        while (l < r) {
            // 向上取整计算中点，避免 l = mid 时死循环
            int mid = (l + r + 1) >> 1;
            // 能放下至少 m 个球，尝试放大最小磁力
            if (count(mid) >= m) {
                l = mid;
            } else {
                r = mid - 1;
            }
        }
        return l;
    }
};
