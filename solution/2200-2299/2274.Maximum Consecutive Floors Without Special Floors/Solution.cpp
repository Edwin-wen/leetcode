// clang-format off
// ============================================================================
// 2274. 不含特殊楼层的最大连续楼层数 - 方法一：排序
//
// 【算法思路】
// 特殊楼层将区间 [bottom, top] 划分成若干不含特殊楼层的连续空段。
// 将 special 数组升序排序后，所有空段的长度分别为：首段 special[0] - bottom、尾段 top - special[n-1]，以及相邻特殊楼层之间 special[i] - special[i-1] - 1。
// 遍历所有空段取最大值即可。
//
// 【图示推演】
// 以 bottom = 2, top = 9, special = [4, 6] 为例：
//   排序后 special = [4, 6]
//   首段 [2, 3]: 4 - 2 = 2
//   中段 [5, 5]: 6 - 4 - 1 = 1
//   尾段 [7, 9]: 9 - 6 = 3 -> 最大连续楼层数 ans = 3
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，主要为排序开销，其中 n 为 special 数组长度。
// 空间复杂度：O(log n)，为排序所需的栈空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxConsecutive(int bottom, int top, vector<int>& special) {
        ranges::sort(special);
        // 先计算首段 [bottom, special[0]-1] 与尾段 [special.back()+1, top] 的较大值
        int ans = max(special[0] - bottom, top - special.back());
        for (int i = 1; i < special.size(); ++i) {
            // 枚举相邻两个特殊楼层之间的连续空段长度并更新最大值
            ans = max(ans, special[i] - special[i - 1] - 1);
        }
        return ans;
    }
};
