// clang-format off
// ============================================================================
// 1764. 通过连接另一个数组的子数组得到一个数组 - 方法一：贪心枚举
//
// 【算法思路】
// 需要按顺序在 nums 中找到互不相交的子数组依次匹配 groups[0], groups[1], ...。
// 贪心策略：对于当前待匹配的 groups[i]，尽早匹配一定不劣于推迟匹配（能为后续组留下更多剩余空间）。
// 用指针 i 指向当前组、指针 j 扫描 nums：若从 j 开始能完整匹配 groups[i]，则 j 前进 groups[i].length 且 i 加 1；否则 j 加 1。
//
// 【图示推演】
// 以 groups = [[1,-1,-1], [3,-2,0]], nums = [1,-1,0,1,-1,-1,3,-2,0] 为例：
//   i=0, j=0..2: [1,-1,0] 等均不匹配 [1,-1,-1] -> j 逐步右移至 3
//   i=0, j=3:    nums[3..5]=[1,-1,-1] 匹配成功 -> j=3+3=6, i=1
//   i=1, j=6:    nums[6..8]=[3,-2,0] 匹配成功  -> j=6+3=9, i=2
//   i == 2 == groups.length -> 返回 true
//
// 【复杂度分析】
// 时间复杂度：O(m * L)，其中 m 为 nums 长度，L 为各组长度之和（最坏不超过 O(m * n)）。
// 空间复杂度：O(1)，仅使用指针变量（切片比较语言为 O(max_group_len)）。
// ============================================================================
// clang-format on

class Solution {
public:
    bool canChoose(vector<vector<int>>& groups, vector<int>& nums) {
        auto check = [&](vector<int>& a, vector<int>& b, int j) {
            int m = a.size(), n = b.size();
            // 逐元素检查 nums 从下标 j 开始是否与目标组 a 完全匹配
            int i = 0;
            for (; i < m && j < n; ++i, ++j) {
                if (a[i] != b[j]) {
                    return false;
                }
            }
            return i == m;
        };
        int n = groups.size(), m = nums.size();
        int i = 0;
        // 贪心匹配：成功则跳过整组长度并推进组指针 i
        for (int j = 0; i < n && j < m;) {
            if (check(groups[i], nums, j)) {
                j += groups[i].size();
                ++i;
            // 当前位置不匹配，nums 起点右移一位继续尝试
            } else {
                ++j;
            }
        }
        return i == n;
    }
};