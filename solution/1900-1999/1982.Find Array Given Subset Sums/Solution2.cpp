// clang-format off
// ============================================================================
// 1982. 从子集的和还原数组 - 方法二：排序 + 频率拆分
//
// 【算法思路】
// 1. 将 sums 升序排序，最大两个子集和之差 d = sums[k-1] - sums[k-2] 必然是原数组中某个元素的绝对值（因为最大和与次大和仅差一个最小绝对值元素）。
// 2. 用哈希表统计当前各子集和频次，从小到大将 sums 配对拆分为两半：sums1（不含 d）与 sums2（含 d，即每个元素加 d）。
// 3. 原数组一定包含空集和 0：若 sums1 含 0，说明该元素取正 +d，下一轮保留 sums1；若 sums2 含 0，说明该元素取负 -d，下一轮保留 sums2。
// 4. 重复 n 轮即可还原全部 n 个元素。
//
// 【图示推演】
// 示例：sums = [-3,-2,-1,0,0,1,2,3]
//   第 1 轮：d = 3 - 2 = 1，拆为 sums1=[-3,-1,0,2], sums2=[-2,0,1,3]
//   sums2 含 0 -> 取 -1 并保留 sums2，继续迭代至还原 3 个数
//
// 【复杂度分析】
// 时间复杂度：O(n * 2^n)，排序 O(n * 2^n)，后续每轮规模减半总计 O(2^n)。
// 空间复杂度：O(2^n)，用于存储计数表与拆分后的两半数组。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> recoverArray(int n, vector<int>& sums) {
        sort(sums.begin(), sums.end());
        vector<int> ans(n);
        unordered_map<int, int> cnt;
        for (int i = n; i; --i) {
            cnt.clear();
            int k = 1 << i;
            // 最大两个子集和之差 d 为当前待还原元素的绝对值
            int d = sums[k - 1] - sums[k - 2];
            for (int j = 0; j < k; ++j) {
                cnt[sums[j]]++;
            }
            vector<int> sums1, sums2;
            int sign = 1;
            for (int j = 0; j < k; ++j) {
                if (cnt[sums[j]] == 0) {
                    continue;
                }
                // 将子集和配对拆分为不含 d 的 sums1 与含 d 的 sums2
                --cnt[sums[j]];
                --cnt[sums[j] + d];
                sums1.push_back(sums[j]);
                sums2.push_back(sums[j] + d);
                // 若 sums2 包含空集和 0，则当前元素应取负号 -d
                if (sums2.back() == 0) {
                    sign = -1;
                }
            }
            ans[i - 1] = sign * d;
            for (int j = 0; j < k / 2; ++j) {
                sums[j] = sign == 1 ? sums1[j] : sums2[j];
            }
        }
        return ans;
    }
};