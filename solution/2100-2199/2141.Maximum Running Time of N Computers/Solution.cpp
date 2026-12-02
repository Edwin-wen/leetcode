// clang-format off
// ============================================================================
// 2141. 同时运行 N 台电脑的最长时间 - 方法一：二分查找
// 【算法思路】
// 若能让 n 台电脑同时运行 t 分钟，则必然也能运行更短时间，因此可行性具有单调性，可在 [0, sum(batteries)] 上二分最大运行时间 mid。
// 由于同一块电池在同一时刻至多为一台电脑供电，每块电池对时长 mid 的有效贡献上限为 min(x, mid)；当且仅当所有电池的有效贡献之和 >= n * mid 时，可同时运行 mid 分钟。
// 【图示推演】
// 以 n = 2, batteries = [3, 3, 3] 为例，总电量 9：
//   检验 mid = 4: 有效贡献和 = min(3,4)*3 = 9 >= 2 * 4 = 8 -> 可行，l = 4
//   检验 mid = 5: 有效贡献和 = min(3,5)*3 = 9 <  2 * 5 = 10 -> 不可行，r = 4
//   区间收敛于 l = r = 4 -> 返回 4
// 【复杂度分析】
// 时间复杂度：O(m log S)，空间复杂度：O(1)，其中 m 为电池数量，S 为所有电池电量之和。
// ============================================================================
// clang-format on

class Solution {
public:
    long long maxRunTime(int n, vector<int>& batteries) {
        long long l = 0, r = 0;
        for (int x : batteries) {
            r += x;
        }
        while (l < r) {
            // 向上取整二分最大同时运行时间 mid
            long long mid = (l + r + 1) >> 1;
            long long s = 0;
            for (int x : batteries) {
                // 每块电池最多贡献 mid 分钟电量
                s += min(1LL * x, mid);
            }
            // 有效总电量达到 n * mid 时说明 mid 可行
            if (s >= n * mid) {
                l = mid;
            } else {
                r = mid - 1;
            }
        }
        return l;
    }
};