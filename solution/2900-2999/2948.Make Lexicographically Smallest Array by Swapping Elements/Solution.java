// clang-format off
// ============================================================================
// 2948. 交换得到字典序最小的数组 - 方法一：排序
//
// 【算法思路】
// 任意差值不超过 limit 的元素可互相交换，由传递性可知：将数组按值排序后，相邻元素差 <= limit 的极长连续段构成一个连通块。
// 同一连通块内的元素可以任意重排到该块占据的原下标集合中，不同连通块之间无法交换。
// 因此按值对下标排序后分段，把每段对应的原下标升序排列，再将段内已排好序的值依次填回即可得到字典序最小的数组。
//
// 【图示推演】
// 以 nums = [1, 5, 3, 9, 8], limit = 2 为例：
//   按值排序 (值, 原下标)：[(1,0), (3,2), (5,1), (8,4), (9,3)]
//   按相邻差 <= 2 切分连通块：
//     块 1: 值 [1, 3, 5], 原下标 [0, 2, 1] -> 排序下标 [0, 1, 2] -> ans[0]=1, ans[1]=3, ans[2]=5
//     块 2: 值 [8, 9],    原下标 [4, 3]    -> 排序下标 [3, 4]    -> ans[3]=8, ans[4]=9
//   最终结果：[1, 3, 5, 8, 9]
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序下标数组以及对各连通块下标分别排序的总开销为 O(n log n)。
// 空间复杂度：O(n)，需要存储下标数组及临时分段下标数组。
// ============================================================================
// clang-format on

class Solution {
    public int[] lexicographicallySmallestArray(int[] nums, int limit) {
        int n = nums.length;
        Integer[] idx = new Integer[n];
        Arrays.setAll(idx, i -> i);
        // 按对应 nums 值升序对下标数组排序
        Arrays.sort(idx, (i, j) -> nums[i] - nums[j]);
        int[] ans = new int[n];
        for (int i = 0; i < n;) {
            int j = i + 1;
            // 向后扩展寻找相邻差 <= limit 的极长连通块 [i, j)
            while (j < n && nums[idx[j]] - nums[idx[j - 1]] <= limit) {
                ++j;
            }
            Integer[] t = Arrays.copyOfRange(idx, i, j);
            // 将当前连通块占据的原下标升序排列
            Arrays.sort(t, (x, y) -> x - y);
            for (int k = i; k < j; ++k) {
                // 把块内有序的元素值依次填回排序后的原下标位置
                ans[t[k - i]] = nums[idx[k]];
            }
            i = j;
        }
        return ans;
    }
}