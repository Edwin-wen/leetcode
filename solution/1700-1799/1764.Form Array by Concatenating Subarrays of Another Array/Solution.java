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
    public boolean canChoose(int[][] groups, int[] nums) {
        int n = groups.length, m = nums.length;
        int i = 0;
        for (int j = 0; i < n && j < m;) {
            // 贪心检查当前位置 j 能否匹配 groups[i]，成功则跳过整组
            if (check(groups[i], nums, j)) {
                j += groups[i].length;
                ++i;
            } else {
                // 当前位置不匹配，右移起点 j
                ++j;
            }
        }
        return i == n;
    }

    private boolean check(int[] a, int[] b, int j) {
        int m = a.length, n = b.length;
        int i = 0;
        // 逐位比对子数组 a 与 b[j..] 是否完全一致
        for (; i < m && j < n; ++i, ++j) {
            if (a[i] != b[j]) {
                return false;
            }
        }
        return i == m;
    }
}