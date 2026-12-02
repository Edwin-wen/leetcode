// clang-format off
// ============================================================================
// 1224. 最大相等频率 - 方法一：双计数器（频次 + 频次的频次）
// 【算法思路】
// 1. 维护每个数字的出现次数 cnt[v]、每个出现次数对应的数字个数 ccnt[f]，以及当前最大出现次数 mx。
// 2. 扫描前缀长度 i，满足删去恰好一个元素后其余频次全相等当且仅当三种情况之一：(1) mx == 1；(2) 仅有频次 mx 与 mx-1 且 ccnt[mx] == 1；(3) 除一个只出现 1 次的数外其余频次均为 mx（即 ccnt[mx]*mx + 1 == i 且 ccnt[1] == 1）。
// 【图示推演】
// nums = [2, 2, 1, 1, 5, 3, 3, 5]
// i=7 ([2,2,1,1,5,3,3]): cnt={2:2,1:2,3:2,5:1}, mx=2, ccnt[2]=3, ccnt[1]=1
// 满足条件(3): ccnt[2]*2 + 1 = 7 == i 且 ccnt[1]==1 -> 更新 ans = 7
// i=8: cnt={2:2,1:2,3:2,5:2}, 三种条件均不满足 -> 最终返回 7
// 【复杂度分析】
// 时间复杂度：O(n)；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxEqualFreq(vector<int>& nums) {
        unordered_map<int, int> cnt;
        unordered_map<int, int> ccnt;
        int ans = 0, mx = 0;
        for (int i = 1; i <= nums.size(); ++i) {
            int v = nums[i - 1];
            // 更新数字 v 频次前，先将其旧频次的计数减 1
            if (cnt[v]) --ccnt[cnt[v]];
            ++cnt[v];
            mx = max(mx, cnt[v]);
            ++ccnt[cnt[v]];
            if (mx == 1)
                ans = i;
            // 情形二：仅有一个数出现 mx 次，其余数均出现 mx - 1 次
            else if (ccnt[mx] * mx + ccnt[mx - 1] * (mx - 1) == i && ccnt[mx] == 1)
                ans = i;
            // 情形三：仅有一个数出现 1 次，其余数均出现 mx 次
            else if (ccnt[mx] * mx + 1 == i && ccnt[1] == 1)
                ans = i;
        }
        return ans;
    }
};