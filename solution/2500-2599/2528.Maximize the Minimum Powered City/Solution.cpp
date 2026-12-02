// clang-format off
// ============================================================================
// 2528. 最大化城市的最小电量 - 方法一：二分答案 + 差分数组 + 贪心
// 【算法思路】
// 先用差分数组 d 和前缀和 s 预处理出每座城市的初始电量 s[i]（城市 i 的供电站覆盖区间 [max(0, i-r), min(n-1, i+r)]）。
// 最小电量具有单调性，因此二分目标最小电量 x。验证 check(x, k) 时从左到右扫描城市，用差分数组维护新建供电站的增量 t：若当前城市电量 s[i] + t < x，则缺口 dist = x - (s[i] + t)；若剩余预算 k < dist 则不可行，否则贪心地将这 dist 座新电站全部建在能覆盖 i 的最右位置 j = min(i + r, n - 1)，从而最大化惠及后续城市，并用差分数组记录其覆盖区间增量。
// 【图示推演】
// 以 stations = [1, 2, 4, 5, 0], r = 1, k = 2 为例：
//   初始电量 s = [3, 7, 11, 9, 5]
//   检验 x = 5：i=0 时 s[0]=3 < 5，缺口 dist=2，建在 j=min(0+1,4)=1（覆盖 [0,2]）
//   更新后电量 [5, 9, 13, 9, 5]，均 >= 5 且消耗 k=2 -> x=5 可行；x=6 需补建 3 座 > k -> 返回 5。
// 【复杂度分析】
// 时间复杂度：O(n log M)，M 为电量的二分上界；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
public:
    long long maxPower(vector<int>& stations, int r, int k) {
        int n = stations.size();
        long long d[n + 1];
        memset(d, 0, sizeof d);
        for (int i = 0; i < n; ++i) {
            int left = max(0, i - r), right = min(i + r, n - 1);
            // 用差分数组统计每座城市供电站的初始覆盖区间
            d[left] += stations[i];
            d[right + 1] -= stations[i];
        }
        long long s[n + 1];
        s[0] = d[0];
        for (int i = 1; i < n + 1; ++i) {
            s[i] = s[i - 1] + d[i];
        }
        auto check = [&](long long x, int k) {
            memset(d, 0, sizeof d);
            long long t = 0;
            for (int i = 0; i < n; ++i) {
                t += d[i];
                // 计算当前城市 i 距离目标电量 x 的缺口 dist
                long long dist = x - (s[i] + t);
                if (dist > 0) {
                    if (k < dist) {
                        return false;
                    }
                    k -= dist;
                    // 贪心将新建电站建在能覆盖 i 的最右位置 j = min(i + r, n - 1)
                    int j = min(i + r, n - 1);
                    int left = max(0, j - r), right = min(j + r, n - 1);
                    d[left] += dist;
                    d[right + 1] -= dist;
                    t += dist;
                }
            }
            return true;
        };
        long long left = 0, right = 1e12;
        while (left < right) {
            // 二分上界（向上取整）寻找最大的可行最小电量
            long long mid = (left + right + 1) >> 1;
            if (check(mid, k)) {
                left = mid;
            } else {
                right = mid - 1;
            }
        }
        return left;
    }
};
