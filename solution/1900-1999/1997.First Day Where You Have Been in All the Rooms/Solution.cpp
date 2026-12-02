// clang-format off
// ============================================================================
// 1997. 访问完所有房间的第一天 - 方法一：动态规划
//
// 【算法思路】
// 1. 定义 f[i] 表示第一次访问到房间 i 时的日期编号，初始 f[0] = 0，答案为 f[n - 1]。
// 2. 因为 0 <= nextVisit[i] <= i，要首次到达房间 i，必先首次到达房间 i - 1（耗时 f[i - 1] 天），此时房间 i - 1 访问次数为奇数，下一天（+1 天）回退到房间 nextVisit[i - 1]。
// 3. 此时区间 [nextVisit[i - 1], i - 1] 内各房间访问奇偶性与第一次从 nextVisit[i - 1] 走到 i - 1 时完全一致，因此再次走到 i - 1 需要 f[i - 1] - f[nextVisit[i - 1]] 天；最后再花 +1 天进入房间 i。
// 4. 状态转移方程：f[i] = (2 * f[i - 1] - f[nextVisit[i - 1]] + 2 + mod) % mod。
//
// 【图示推演】
// 示例：nextVisit = [0, 0, 2]
//   f[0] = 0
//   f[1] = 2*f[0] - f[0] + 2 = 2
//   f[2] = 2*f[1] - f[0] + 2 = 4 - 0 + 2 = 6
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为房间总数，一次线性递推即可完成。
// 空间复杂度：O(n)，用于存储 DP 数组 f。
// ============================================================================
// clang-format on

class Solution {
public:
    int firstDayBeenInAllRooms(vector<int>& nextVisit) {
        int n = nextVisit.size();
        vector<long long> f(n);
        const int mod = 1e9 + 7;
        for (int i = 1; i < n; ++i) {
            // 首次到 i-1 -> 回退(+1) -> 重走到 i-1(f[i-1]-f[next]) -> 进 i(+1)，加 mod 防负数
            f[i] = (f[i - 1] + 1 + f[i - 1] - f[nextVisit[i - 1]] + 1 + mod) % mod;
        }
        // 返回首次访问最后一个房间 n-1 的日期编号
        return f[n - 1];
    }
};