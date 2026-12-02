// clang-format off
// ============================================================================
// 1502. 判断能否形成等差数列 - 方法二：哈希表 + 数学
// 【算法思路】
// 若能重排为等差数列，首项必为最小值 a、末项必为最大值 b，公差 d = (b - a) / (n - 1) 必须为整数。
// 将所有元素存入哈希集合后，依次检验 a + d * i (0 <= i < n) 是否全部存在于集合中，从而无需排序在线性时间内完成判定。
// 【图示推演】
// arr = [3, 5, 1], n = 3 -> min a = 1, max b = 5
// (5 - 1) % (3 - 1) == 0 -> 公差 d = 2
// 依次检查 1, 3, 5 均在集合 {3, 5, 1} 中 -> 返回 true
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为数组长度。
// ============================================================================
// clang-format on

class Solution {
    public boolean canMakeArithmeticProgression(int[] arr) {
        int n = arr.length;
        int a = arr[0], b = arr[0];
        Set<Integer> s = new HashSet<>();
        for (int x : arr) {
            a = Math.min(a, x);
            b = Math.max(b, x);
            s.add(x);
        }
        // 极差无法被 n - 1 整除则不可能构成等差数列
        if ((b - a) % (n - 1) != 0) {
            return false;
        }
        // 计算理论公差 d
        int d = (b - a) / (n - 1);
        for (int i = 0; i < n; ++i) {
            // 检查等差数列每一项是否都在集合中
            if (!s.contains(a + d * i)) {
                return false;
            }
        }
        return true;
    }
}