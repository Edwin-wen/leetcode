// clang-format off
// ============================================================================
// 2975. 移除栅栏得到的正方形田地的最大面积 - 方法一：枚举
//
// 【算法思路】
// 保留任意两条水平栅栏（含边界 1 和 m）与任意两条垂直栅栏（含边界 1 和 n），若两水平栅栏间距等于两垂直栅栏间距 h，则可围成边长为 h 的正方形。
// 由于栅栏数量 <= 600，分别将水平栅栏与垂直栅栏补上边界并排序，双重循环枚举所有两两间距，存入集合 hs 与 vs。
// 求两集合交集中的最大边长 ans：若存在公共边长则返回 ans^2 mod (10^9 + 7)，否则返回 -1。
//
// 【图示推演】
// 以 m = 4, n = 3, hFences = [2, 3], vFences = [2] 为例：
//   水平坐标：[1, 2, 3, 4] -> 两两间距集合 hs = {1, 2, 3}
//   垂直坐标：[1, 2, 3]    -> 两两间距集合 vs = {1, 2}
//   交集 hs ∩ vs = {1, 2} -> 最大边长 ans = 2 -> 最大面积 = 2 * 2 = 4
//
// 【复杂度分析】
// 时间复杂度：O(h^2 + v^2)，h、v 分别为水平与垂直栅栏数量，枚举所有间距并求交集。
// 空间复杂度：O(h^2 + v^2)，哈希集合存储所有可能间距。
// ============================================================================
// clang-format on

class Solution {
    public int maximizeSquareArea(int m, int n, int[] hFences, int[] vFences) {
        Set<Integer> hs = f(hFences, m);
        Set<Integer> vs = f(vFences, n);
        // 对水平间距集合与垂直间距集合取交集
        hs.retainAll(vs);
        int ans = -1;
        final int mod = (int) 1e9 + 7;
        for (int x : hs) {
            // 遍历公共边长找到最大正方形边长 ans
            ans = Math.max(ans, x);
        }
        return ans > 0 ? (int) (1L * ans * ans % mod) : -1;
    }

    private Set<Integer> f(int[] nums, int k) {
        int n = nums.length;
        nums = Arrays.copyOf(nums, n + 2);
        nums[n] = 1;
        nums[n + 1] = k;
        Arrays.sort(nums);
        Set<Integer> s = new HashSet<>();
        for (int i = 0; i < nums.length; ++i) {
            for (int j = 0; j < i; ++j) {
                // 枚举任意两条栅栏的间距存入集合
                s.add(nums[i] - nums[j]);
            }
        }
        return s;
    }
}