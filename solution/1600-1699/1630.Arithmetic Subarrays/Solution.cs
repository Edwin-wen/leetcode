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
//
// 【语言实现说明】
// C# 实现直接拷贝子数组并排序，再线性检查相邻元素差值是否恒等，时间复杂度 O(m * n log n)，空间复杂度 O(n)。
// ============================================================================

public class Solution {
    public bool Check(int[] arr) {
        // 对当前查询的子数组升序排序
        Array.Sort(arr);
        // 取前两项之差作为候选公差
        int diff = arr[1] - arr[0];
        for (int i = 2; i < arr.Length; i++) {
            // 若任意相邻两项之差不等则无法构成等差数列
            if (arr[i] - arr[i - 1] != diff) {
                return false;
            }
        }
        return true;
    }

    public IList<bool> CheckArithmeticSubarrays(int[] nums, int[] l, int[] r) {
        List<bool> ans = new List<bool>();
        for (int i = 0; i < l.Length; i++) {
            int[] arr = new int[r[i] - l[i] + 1];
            for (int j = 0; j < arr.Length; j++) {
                arr[j] = nums[l[i] + j];
            }
            ans.Add(Check(arr));
        }
        return ans;
    }
}
