// clang-format off
// ============================================================================
// 2838. 英雄可以获得的最大金币数 - 方法一：排序 + 前缀和 + 二分查找
//
// 【算法思路】
// 力量为 h 的英雄可以击败所有力量 monsters[j] <= h 的怪物并获得对应金币。
// 将怪物下标 idx 按怪物力量 monsters[j] 升序排序，并预处理排序后对应金币的前缀和数组 s。
// 对每位英雄的力量 h，二分查找第一个力量严格大于 h 的怪物位置 i（upper_bound），前缀和 s[i] 即为该英雄可获最大金币数。
//
// 【图示推演】
// 以 heroes = [1, 4, 2], monsters = [1, 1, 5, 2, 3], coins = [2, 3, 4, 5, 6] 为例：
//   按怪物力量排序后：力量 [1, 1, 2, 3, 5]，金币 [2, 3, 5, 6, 4]
//   金币前缀和 s = [0, 2, 5, 10, 16, 20]
//   h=1 -> 首个 >1 的下标为 2 -> s[2] = 5
//   h=4 -> 首个 >4 的下标为 4 -> s[4] = 16
//   h=2 -> 首个 >2 的下标为 3 -> s[3] = 10 => 返回 [5, 16, 10]
//
// 【复杂度分析】
// 时间复杂度：O((m + n) log m)，排序怪物 O(m log m)，n 次二分查找 O(n log m)。
// 空间复杂度：O(m)，用于存储排序下标数组 idx 和前缀和数组 s。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<long long> maximumCoins(vector<int>& heroes, vector<int>& monsters, vector<int>& coins) {
        int m = monsters.size();
        vector<int> idx(m);
        iota(idx.begin(), idx.end(), 0);
        // 按怪物力量从小到大对下标数组排序
        sort(idx.begin(), idx.end(), [&](int i, int j) {
            return monsters[i] < monsters[j];
        });
        long long s[m + 1];
        s[0] = 0;
        for (int i = 1; i <= m; ++i) {
            // 预处理排序后怪物对应金币的前缀和
            s[i] = s[i - 1] + coins[idx[i - 1]];
        }
        vector<long long> ans;
        auto search = [&](int x) {
            int l = 0, r = m;
            while (l < r) {
                int mid = (l + r) >> 1;
                // 二分查找首个力量严格大于 x 的怪物位置
                if (monsters[idx[mid]] > x) {
                    r = mid;
                } else {
                    l = mid + 1;
                }
            }
            return l;
        };
        for (int h : heroes) {
            // 前缀和 s[search(h)] 即为英雄 h 可得最大金币数
            ans.push_back(s[search(h)]);
        }
        return ans;
    }
};