// clang-format off
// ============================================================================
// 2343. 裁剪数字后查询第 K 小的数字 - 方法一：模拟 + 排序
// 【算法思路】
// 对于每次查询 [k, trim]，截取 nums 中每个字符串最右侧长度为 trim 的后缀，并与原下标 j 组成二元组 (后缀, j)。
// 由于所有后缀长度相等，直接按字符串字典序升序排序即等价于按数值大小升序排序（自动兼容前导 0），相等时按原下标 j 升序排列。
// 排序后取第 k - 1 个二元组对应的原下标存入答案数组即可。
// 【图示推演】
// nums = [「102」, 「473」, 「251」, 「814」], query = [4, 2]
// 截取后 2 位带下标: [(「02」,0), (「73」,1), (「51」,2), (「14」,3)]
// 排序后: [(「02」,0), (「14」,3), (「51」,2), (「73」,1)] -> 第 4 小下标为 1
// 【复杂度分析】
// 时间复杂度：O(m * n * s * log n)，m 为查询数，n 为数组长度，s 为字符串长度。
// 空间复杂度：O(n * s)，每次查询构造裁剪后的二元组数组。
// ============================================================================
// clang-format on

class Solution {
    public int[] smallestTrimmedNumbers(String[] nums, int[][] queries) {
        int n = nums.length;
        int m = queries.length;
        int[] ans = new int[m];
        String[][] t = new String[n][2];
        for (int i = 0; i < m; ++i) {
            int k = queries[i][0], trim = queries[i][1];
            for (int j = 0; j < n; ++j) {
                // 提取后 trim 位子串并保存原下标
                t[j] = new String[] {nums[j].substring(nums[j].length() - trim), String.valueOf(j)};
            }
            Arrays.sort(t, (a, b) -> {
                int x = a[0].compareTo(b[0]);
                // 后缀相同时按原下标数值升序排列
                return x == 0 ? Long.compare(Integer.valueOf(a[1]), Integer.valueOf(b[1])) : x;
            });
            // 取排序后第 k-1 项的原始下标
            ans[i] = Integer.valueOf(t[k - 1][1]);
        }
        return ans;
    }
}