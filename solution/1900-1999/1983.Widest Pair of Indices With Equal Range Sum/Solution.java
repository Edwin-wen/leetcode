// clang-format off
// ============================================================================
// 1983. 范围和相等的最宽索引对 - 方法一：差分前缀和 + 哈希表
//
// 【算法思路】
// 1. 区间 [i, j] 上 nums1 与 nums2 的和相等，等价于差分数组 diff[k] = nums1[k] - nums2[k] 在 [i, j] 上的子数组和为 0。
// 2. 维护差分数组的前缀和 s，并用哈希表 d 记录每个前缀和首次出现的下标（初始 d[0] = -1）。
// 3. 遍历下标 i：若 s 已在 d 中出现，则区间 [d[s]+1, i] 的和为 0，用 i - d[s] 更新最大宽度；否则记录 d[s] = i。
//
// 【图示推演】
// 示例：nums1 = [1, 1, 0, 1], nums2 = [0, 1, 1, 0]
//   diff = [1, 0, -1, 1]，前缀和 s 依次为：1, 1, 0, 1
//   i=0: s=1 -> d[1]=0
//   i=1: s=1 -> ans=max(0, 1-0)=1
//   i=2: s=0 -> ans=max(1, 2-(-1))=3
//   i=3: s=1 -> ans=max(3, 3-0)=3 => 返回 3
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为数组长度，仅需一次线性扫描。
// 空间复杂度：O(n)，哈希表最多存储 n + 1 个不同的前缀和。
// ============================================================================
// clang-format on

class Solution {
    public int widestPairOfIndices(int[] nums1, int[] nums2) {
        Map<Integer, Integer> d = new HashMap<>();
        d.put(0, -1);
        int n = nums1.length;
        int s = 0;
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            // 累加对应位置差值得到差分前缀和
            s += nums1[i] - nums2[i];
            if (d.containsKey(s)) {
                // 前缀和再次出现，更新最宽索引对距离
                ans = Math.max(ans, i - d.get(s));
            } else {
                // 记录该前缀和首次出现的下标
                d.put(s, i);
            }
        }
        return ans;
    }
}