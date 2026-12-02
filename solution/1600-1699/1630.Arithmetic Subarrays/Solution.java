// clang-format off
// ============================================================================
// 1630. 等差子数组 - 方法一：数学性质 + 哈希集合
// 【算法思路】
// 长度为 n 的子数组 nums[l..r] 若能重排为等差数列，其最小值 a1 必为首项、最大值 an 必为末项，且 (an - a1) 必须能被 (n - 1) 整除，公差 d = (an - a1) / (n - 1)。
// 将子数组元素存入哈希集合 s，先检验整除条件，再依次验证 a1 + (i - 1) * d（i = 1..n-1）是否均在集合 s 中；全部存在则返回 true，否则返回 false。
// 【图示推演】
// 以 nums = [4, 6, 5, 9, 3, 7], 查询 [2, 5]（子数组 [5, 9, 3, 7]）为例：
// n = 4, a1 = 3, an = 9, s = {3, 5, 7, 9}
// (9 - 3) % (4 - 1) == 0 -> 公差 d = 6 / 3 = 2
// 依次检查 3, 5, 7 均在 s 中 -> 返回 true
// 【复杂度分析】
// 时间复杂度：O(nm)，共 m 次查询，每次查询线性扫描子数组并哈希校验。
// 空间复杂度：O(n)，哈希集合存储当前子数组元素。
// ============================================================================
// clang-format on

class Solution {
    public List<Boolean> checkArithmeticSubarrays(int[] nums, int[] l, int[] r) {
        List<Boolean> ans = new ArrayList<>();
        for (int i = 0; i < l.length; ++i) {
            ans.add(check(nums, l[i], r[i]));
        }
        return ans;
    }

    private boolean check(int[] nums, int l, int r) {
        Set<Integer> s = new HashSet<>();
        int n = r - l + 1;
        int a1 = 1 << 30, an = -a1;
        for (int i = l; i <= r; ++i) {
            s.add(nums[i]);
            a1 = Math.min(a1, nums[i]);
            an = Math.max(an, nums[i]);
        }
        // 极差不能被 n - 1 整除时直接返回 false
        if ((an - a1) % (n - 1) != 0) {
            return false;
        }
        // 求唯一公差 d
        int d = (an - a1) / (n - 1);
        for (int i = 1; i < n; ++i) {
            // 校验等差数列各项是否均在哈希集合中
            if (!s.contains(a1 + (i - 1) * d)) {
                return false;
            }
        }
        return true;
    }
}