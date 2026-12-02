// clang-format off
// ============================================================================
// 2333. 最小差值平方和 - 方法一：贪心 + 桶计数
// 【算法思路】
// 对 nums1 或 nums2 的任意一次 ±1 操作均可使对应位置的绝对差值 d[i] = |nums1[i] - nums2[i]| 减 1，故可将总操作预算合并为 k = k1 + k2。
// 若所有绝对差值之和 s <= k，可直接全部归零返回 0。否则用计数数组 cnt 统计每个差值出现的次数（值域 <= 10^5）。
// 因平方函数严格凸，优先削减最大差值收益最高：从最大差值 mx 向下扫描，每次最多将 take = min(cnt[v], k) 个 v 降为 v - 1，预算耗尽即停，最后累加 v^2 * cnt[v]。
// 【图示推演】
// nums1 = [1,4,10,12], nums2 = [5,8,6,9], k = 1+1 = 2
// 差值 = [4, 4, 4, 3] -> cnt[4]=3, cnt[3]=1, mx=4
// v=4: take = min(3, 2) = 2 -> cnt[4]=1, cnt[3]=3, k=0 停止
// 平方和 = 1 * 4^2 + 3 * 3^2 = 16 + 27 = 43
// 【复杂度分析】
// 时间复杂度：O(n + M)，n 为数组长度，M = max|nums1[i] - nums2[i]| <= 10^5。
// 空间复杂度：O(M)，桶计数数组占用 O(M) 空间。
// ============================================================================
// clang-format on

class Solution {
public:
    long long minSumSquareDiff(vector<int>& nums1, vector<int>& nums2, int k1, int k2) {
        int k = k1 + k2;
        long long s = 0;
        int mx = 0;
        vector<int> cnt(100001);
        for (int i = 0; i < nums1.size(); ++i) {
            int v = abs(nums1[i] - nums2[i]);
            ++cnt[v];
            s += v;
            mx = max(mx, v);
        }
        // 若总差值和不超过总操作预算 k，可全部清零
        if (s <= k) {
            return 0;
        }
        for (int v = mx; v > 0 && k > 0; --v) {
            if (cnt[v] == 0) {
                continue;
            }
            // 从最大差值层向下贪心削减，整层或部分下移至 v-1
            int take = min(cnt[v], k);
            k -= take;
            cnt[v] -= take;
            cnt[v - 1] += take;
        }
        long long ans = 0;
        for (int v = 0; v <= mx; ++v) {
            // 按最终各差值出现次数累加平方和
            ans += 1LL * v * v * cnt[v];
        }
        return ans;
    }
};
