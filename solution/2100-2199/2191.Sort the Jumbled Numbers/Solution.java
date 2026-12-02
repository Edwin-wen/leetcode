// clang-format off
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
// clang-format on

class Solution {
    private int[] mapping;

    public int[] sortJumbled(int[] mapping, int[] nums) {
        this.mapping = mapping;
        int n = nums.length;
        int[][] arr = new int[n][0];
        for (int i = 0; i < n; ++i) {
            // 存入 {映射值, 原下标} 以便稳定排序
            arr[i] = new int[] {f(nums[i]), i};
        }
        // 按映射值升序排序，相同则按原下标升序
        Arrays.sort(arr, (a, b) -> a[0] == b[0] ? a[1] - b[1] : a[0] - b[0]);
        int[] ans = new int[n];
        for (int i = 0; i < n; ++i) {
            ans[i] = nums[arr[i][1]];
        }
        return ans;
    }

    private int f(int x) {
        // 特判 x == 0 的情况
        if (x == 0) {
            return mapping[0];
        }
        int y = 0;
        // 从低位向高位按位权 k 构造映射后的整数
        for (int k = 1; x > 0; x /= 10) {
            int v = mapping[x % 10];
            y = k * v + y;
            k *= 10;
        }
        return y;
    }
}