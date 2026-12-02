// clang-format off
// ============================================================================
// 1787. 使所有区间的异或结果为零 - 方法一：动态规划
//
// 【算法思路】
// 任意长度为 k 的连续区间异或和为 0，由相邻窗口异或相等可推出 nums[i] == nums[i + k]，即修改后的数组必以 k 为周期，且一个周期内 k 个数异或和为 0。
// 将下标按模 k 分成 k 组，统计每组大小 size[i] 及各数值出现次数 cnt[i][v]。
// 滚动数组 f[j] 表示处理到当前组时异或和为 j 的最小修改次数。转移分两类：整组改成一个未在组内出现的新值（代价 min(f) + size[i]），或改成组内已有值 v（代价 f[j ^ v] + size[i] - cnt[i][v]）。最终返回 f[0]。
//
// 【图示推演】
// 以 nums = [1, 2, 0, 3, 0], k = 1 为例：
//   仅 1 组 (size=5)，cnt[0] = {0:2, 1:1, 2:1, 3:1}
//   初始 f[0]=0，其余为 inf -> min(f)=0
//   目标异或和 j=0：取组内已有值 v=0 -> f[0^0] + 5 - 2 = 3
//   最终 f[0] = 3
//
// 【复杂度分析】
// 时间复杂度：O(k * U + n * U)，其中 U = 2^10 = 1024 为值域上限，n 为数组长度。
// 空间复杂度：O(U + n)，用于存储滚动 DP 数组与各组频次哈希表。
// ============================================================================
// clang-format on

class Solution {
public:
    int minChanges(vector<int>& nums, int k) {
        int n = 1 << 10;
        unordered_map<int, int> cnt[k];
        vector<int> size(k);
        for (int i = 0; i < nums.size(); ++i) {
            // 按 i % k 将元素分组，统计每组大小及各数值出现频次
            cnt[i % k][nums[i]]++;
            size[i % k]++;
        }
        vector<int> f(n, 1 << 30);
        f[0] = 0;
        for (int i = 0; i < k; ++i) {
            int mi = *min_element(f.begin(), f.end());
            // 情形一：将第 i 组全部改为组外新值，统一初始化为 min(f) + size[i]
            vector<int> g(n, mi + size[i]);
            for (int j = 0; j < n; ++j) {
                for (auto& [v, c] : cnt[i]) {
                    // 情形二：枚举组内已有值 v，省去 c 次修改，更新 g[j]
                    g[j] = min(g[j], f[j ^ v] + size[i] - c);
                }
            }
            f = move(g);
        }
        return f[0];
    }
};