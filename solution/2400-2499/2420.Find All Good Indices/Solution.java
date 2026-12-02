// clang-format off
// ============================================================================
// 2420. 找到所有好下标 - 方法一：前后缀递推
// 【算法思路】
// 下标 i 为好下标需满足：其左侧连续 k 个元素非递增，且右侧连续 k 个元素非递减。左右两个条件相互独立，可分别线性递推预处理。
// 定义 decr[i] 为下标 i 之前（以 i-1 结尾）的最长非递增子数组长度，incr[i] 为下标 i 之后（以 i+1 开头）的最长非递减子数组长度；最后枚举 i in [k, n - k)，将同时满足 decr[i] >= k 且 incr[i] >= k 的下标加入答案。
// 【图示推演】
// 以 nums = [2, 1, 1, 1, 3, 4, 1], k = 2 为例：
//   decr = [1, 1, 2, 3, 4, 1, 1]  (i 左侧最长非增长度)
//   incr = [1, 3, 2, 2, 1, 1, 1]  (i 右侧最长非减长度)
//   检查 i in [2, 5)：
//     i=2: decr=2>=2, incr=2>=2 -> 好下标
//     i=3: decr=3>=2, incr=2>=2 -> 好下标
//     i=4: decr=4>=2, incr=1<2  -> 非好下标  => 返回 [2, 3]
// 【复杂度分析】
// 时间复杂度：O(n)，正反两次线性递推加一次扫描收集答案。
// 空间复杂度：O(n)，用于存储 decr 和 incr 两个辅助数组。
// ============================================================================
// clang-format on

class Solution {
    public List<Integer> goodIndices(int[] nums, int k) {
        int n = nums.length;
        int[] decr = new int[n];
        int[] incr = new int[n];
        Arrays.fill(decr, 1);
        Arrays.fill(incr, 1);
        for (int i = 2; i < n - 1; ++i) {
            // 正向递推 i 左侧非递增连续长度 decr[i]
            if (nums[i - 1] <= nums[i - 2]) {
                decr[i] = decr[i - 1] + 1;
            }
        }
        for (int i = n - 3; i >= 0; --i) {
            // 逆向递推 i 右侧非递减连续长度 incr[i]
            if (nums[i + 1] <= nums[i + 2]) {
                incr[i] = incr[i + 1] + 1;
            }
        }
        List<Integer> ans = new ArrayList<>();
        for (int i = k; i < n - k; ++i) {
            // 收集满足 decr[i] >= k 且 incr[i] >= k 的所有好下标
            if (decr[i] >= k && incr[i] >= k) {
                ans.add(i);
            }
        }
        return ans;
    }
}