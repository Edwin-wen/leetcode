// ============================================================================
// 2191. 将杂乱无章的数字排序 - 方法一：自定义排序
// 【算法思路】
// 按规则将每个原数 x 逐位替换得到映射值 y（注意 x == 0 时直接返回 mapping[0]，避免循环不执行）。从低位向高位遍历时用十进制位权 k 累加 y = k * mapping[x % 10] + y。
// 由于映射值相同时需保持原数组中的相对顺序，将每个元素表示为二元组 (映射值 y, 原下标 i) 存入数组 arr，按字典序升序排序后再按原下标 i 还原原数组元素即可。
// 【图示推演】
// 以 mapping = [8,9,4,0,2,1,3,5,7,6], nums = [991, 338, 38] 为例：
// f(991) = 669 -> (669, 0)
// f(338) = 007 = 7 -> (7, 1)
// f(38)  = 07  = 7 -> (7, 2)
// 排序 arr：[(7, 1), (7, 2), (669, 0)] -> 还原原值：[338, 38, 991]
// 【复杂度分析】
// 时间复杂度：O(n * (log n + log U))，其中 n 为 nums 长度，U 为元素最大值。
// 空间复杂度：O(n)，用于存储二元组数组 arr。
// ============================================================================

public class Solution {
    public int[] SortJumbled(int[] mapping, int[] nums) {
        Func<int, int> f = (int x) => {
            // 特判 x == 0，直接返回 mapping[0]
            if (x == 0) {
                return mapping[0];
            }
            int y = 0;
            int k = 1;
            int num = x;
            // 逐位取出十进制数字并按位权 k 拼出映射值
            while (num != 0) {
                int v = mapping[num % 10];
                y = k * v + y;
                k *= 10;
                num /= 10;
            }
            return y;
        };

        int n = nums.Length;
        List<(int, int)> arr = new List<(int, int)>();
        for (int i = 0; i < n; ++i) {
            // 记录 (映射值, 原下标) 保证相同映射值维持原相对顺序
            arr.Add((f(nums[i]), i));
        }
        // 按元组字典序排序后还原原数组元素
        arr.Sort();

        int[] ans = new int[n];
        for (int i = 0; i < n; ++i) {
            ans[i] = nums[arr[i].Item2];
        }
        return ans;
    }
}