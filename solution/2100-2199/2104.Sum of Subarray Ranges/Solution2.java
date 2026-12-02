// clang-format off
// ============================================================================
// 2104. 子数组范围和 - 方法二：单调栈（贡献法）
//
// 【算法思路】
// 1. 所有子数组的范围和 = 所有子数组的最大值之和 - 所有子数组的最小值之和。将数组所有元素取相反数后，原数组最小值之和的相反数即为取反数组的最大值之和，因此只需实现一次求「所有子数组最大值之和」的函数 f(nums)，答案为 f(nums) + f(-nums)。
// 2. 在 f(nums) 中，用单调递减栈求每个元素 nums[i] 左侧第一个严格大于它的位置 left[i]（为防重复计数，一侧严格大于、另一侧大于等于），以及右侧第一个大于等于它的位置 right[i]。
// 3. nums[i] 作为最大值的子数组共有 (i - left[i]) * (right[i] - i) 个，累加其贡献即可。
//
// 【图示推演】
// nums = [1, 2, 3]:
//   最大值贡献 f([1,2,3]):
//     1: (0-(-1))*(1-0)*1 = 1;  2: (1-(-1))*(2-1)*2 = 4;  3: (2-(-1))*(3-2)*3 = 9 -> mx = 14
//   最小值贡献 f([-1,-2,-3]):
//     -1: 3*(-1) = -3; -2: 2*(-2) = -4; -3: 1*(-3) = -3 -> mi = -10
//   答案 = mx + mi = 14 + (-10) = 4
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个元素入栈、出栈各一次。
// 空间复杂度：O(n)，用于存储单调栈与左右边界数组。
// ============================================================================
// clang-format on

class Solution {
    public long subArrayRanges(int[] nums) {
        long mx = f(nums);
        for (int i = 0; i < nums.length; ++i) {
            // 取反后复用 f 计算所有子数组最小值之和的相反数
            nums[i] *= -1;
        }
        long mi = f(nums);
        return mx + mi;
    }

    private long f(int[] nums) {
        Deque<Integer> stk = new ArrayDeque<>();
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        Arrays.fill(left, -1);
        Arrays.fill(right, n);
        for (int i = 0; i < n; ++i) {
            // 单调栈找左侧第一个严格大于 nums[i] 的下标
            while (!stk.isEmpty() && nums[stk.peek()] <= nums[i]) {
                stk.pop();
            }
            if (!stk.isEmpty()) {
                left[i] = stk.peek();
            }
            stk.push(i);
        }
        stk.clear();
        for (int i = n - 1; i >= 0; --i) {
            // 单调栈找右侧第一个大于等于 nums[i] 的下标
            while (!stk.isEmpty() && nums[stk.peek()] < nums[i]) {
                stk.pop();
            }
            if (!stk.isEmpty()) {
                right[i] = stk.peek();
            }
            stk.push(i);
        }
        long s = 0;
        for (int i = 0; i < n; ++i) {
            // 按左右可选端点数的乘积累加 nums[i] 的最大值贡献
            s += (long) (i - left[i]) * (right[i] - i) * nums[i];
        }
        return s;
    }
}