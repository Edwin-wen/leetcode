// clang-format off
// ============================================================================
// 2274. 不含特殊楼层的最大连续楼层数 - 方法一：排序
//
// 【题目描述】
// Alice 管理着一家公司，并租用大楼的部分楼层作为办公空间。Alice 决定将一些楼层作为 特殊楼层 ，仅用于放松。
//
// 给你两个整数 bottom 和 top ，表示 Alice 租用了从 bottom 到 top（含 bottom 和 top 在内）的所有楼层。另给你一个整数数组 special ，其中 special[i] 表示 Alice 指定用于放松的特殊楼层。
//
// 返回不含特殊楼层的 最大 连续楼层数。
//
// 示例 1：
//
// 输入：bottom = 2, top = 9, special = [4,6]
// 输出：3
// 解释：下面列出的是不含特殊楼层的连续楼层范围：
// - (2, 3) ，楼层数为 2 。
// - (5, 5) ，楼层数为 1 。
// - (7, 9) ，楼层数为 3 。
// 因此，返回最大连续楼层数 3 。
//
// 示例 2：
//
// 输入：bottom = 6, top = 8, special = [7,6,8]
// 输出：0
// 解释：每层楼都被规划为特殊楼层，所以返回 0 。
//
// 提示
//
// - 1 <= special.length <= 10^5
//
// - 1 <= bottom <= special[i] <= top <= 10^9
//
// - special 中的所有值 互不相同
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
