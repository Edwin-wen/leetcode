// clang-format off
// ============================================================================
// 2604. 吃掉所有谷子的最短时间 - 方法一：排序 + 二分查找
// 【算法思路】
// 时间 t 具有单调性：若 t 秒内能吃完所有谷子，则任意大于 t 的时间也一定可行，因此可以二分答案 t。
// 将母鸡位置 hens 和谷子位置 grains 均从小到大排序后，检验给定时间 t 时用双指针贪心分配：位置更靠左的母鸡优先负责当前最靠左的未吃谷子。
// 若当前最左谷子 y 在母鸡 x 左侧，则母鸡必须至少向左走 d = x - y 步；在吃掉 [y, x] 区间内谷子后，若要继续向右吃到位置 grains[j]，
// 可以选择先左再右或先右再左，最小耗时为 min(d, grains[j] - x) + (grains[j] - y)，只要不超过 t 就继续右移指针 j。
// 【图示推演】
// hens = [3, 6, 7], grains = [2, 4, 7, 9]，检验 t = 2：
//   母鸡 x=3: 最左谷子 y=2 (d=1<=2)，吃掉 2；尝试右吃 4：min(1,1)+(4-2)=3>2 停下 -> j=1
//   母鸡 x=6: 最左谷子 y=4 (d=2<=2)，吃掉 4；尝试右吃 7：min(2,1)+(7-4)=4>2 停下 -> j=2
//   母鸡 x=7: 最左谷子 y=7 (d=0<=2)，吃掉 7；尝试右吃 9：min(0,2)+(9-7)=2<=2 -> j=4 (全部吃完)
// 【复杂度分析】
// 时间复杂度：O(n log n + m log m + (n + m) log U)，其中 U 为位置跨度上界。
// 空间复杂度：O(log n + log m)，排序所需栈空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int minimumTime(vector<int>& hens, vector<int>& grains) {
        int m = grains.size();
        // 将母鸡和谷子按坐标升序排序，便于贪心分配
        sort(hens.begin(), hens.end());
        sort(grains.begin(), grains.end());
        int l = 0;
        // 二分上界：最左母鸡吃掉所有谷子的最大耗时
        int r = abs(hens[0] - grains[0]) + grains[m - 1] - grains[0];
        auto check = [&](int t) -> bool {
            int j = 0;
            for (int x : hens) {
                if (j == m) {
                    return true;
                }
                int y = grains[j];
                if (y <= x) {
                    // 当前最左谷子在母鸡左侧，至少需向左走 d 步
                    int d = x - y;
                    if (d > t) {
                        return false;
                    }
                    while (j < m && grains[j] <= x) {
                        ++j;
                    }
                    // 折返策略取先左后右与先右后左的较小耗时，尽量向右多吃
                    while (j < m && min(d, grains[j] - x) + grains[j] - y <= t) {
                        ++j;
                    }
                } else {
                    while (j < m && grains[j] - x <= t) {
                        ++j;
                    }
                }
            }
            return j == m;
        };
        while (l < r) {
            // 二分查找满足 check(mid) 的最小时间
            int mid = (l + r) >> 1;
            if (check(mid)) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }
};