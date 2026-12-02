// clang-format off
// ============================================================================
// 1577. 数的平方等于两数乘积的方法数 - 方法二：哈希表 + 枚举优化
//
// 【算法思路】
// 1. 仅用哈希表 cnt1、cnt2 统计两数组中每个单个元素的出现频次，将空间降至线性。
// 2. 枚举一侧元素 x 以及另一侧频次表中的 (y, v1)：若 y 整除 x^2，令 z = x^2 / y 并查得其频次 v2。
// 3. 若 y == z 则贡献 v1 * (v2 - 1)，否则贡献 v1 * v2；由于有序对 (j, k) 与 (k, j) 各计一次，最后除以 2 即可。
//
// 【图示推演】
// nums1 = [1, 1], nums2 = [1, 1, 1] -> cnt1={1:2}, cnt2={1:3}
// 类型 1: 每个 x=1 对应 y=1, z=1(v1=3, v2=3) -> 2 * (3 * 2) / 2 = 6
// 类型 2: 每个 x=1 对应 y=1, z=1(v1=2, v2=2) -> 3 * (2 * 1) / 2 = 3
// 总计: 6 + 3 = 9
//
// 【复杂度分析】
// - 时间复杂度：O(m * n)，其中 m、n 分别为两数组长度。
// - 空间复杂度：O(m + n)，哈希表仅存储单个元素的频次。
// ============================================================================
// clang-format on

class Solution {
    public int numTriplets(int[] nums1, int[] nums2) {
        var cnt1 = count(nums1);
        var cnt2 = count(nums2);
        return cal(cnt1, nums2) + cal(cnt2, nums1);
    }

    private Map<Integer, Integer> count(int[] nums) {
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int x : nums) {
            cnt.merge(x, 1, Integer::sum);
        }
        return cnt;
    }

    private int cal(Map<Integer, Integer> cnt, int[] nums) {
        long ans = 0;
        for (int x : nums) {
            for (var e : cnt.entrySet()) {
                int y = e.getKey(), v1 = e.getValue();
                // 计算与 y 配对的另一因子 z = x^2 / y，并校验整除与 int 范围
                long z = 1L * x * x / y;
                if (y * z == 1L * x * x && z == (int) z) {
                    int v2 = cnt.getOrDefault((int) z, 0);
                    // 若 y == z 不能选同一位置，故乘以 v2 - 1
                    ans += v1 * (y == z ? v2 - 1 : v2);
                }
            }
        }
        // 有序对 (j, k) 与 (k, j) 重复统计，除以 2 得无序对数
        return (int) (ans / 2);
    }
}
