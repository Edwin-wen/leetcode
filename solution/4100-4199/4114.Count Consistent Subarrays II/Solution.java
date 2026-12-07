// clang-format off
// ============================================================================
// 4114. 统计一致子数组数目 II - 方法一：单调栈
//
// 【算法思路】
// 子数组的按位与不会大于其最小值，二者相等当且仅当区间内每个元素都按位包含该最小值（即 (a & b) == b）。按位包含具有传递性，故可用单调栈维护边界。
// 为避免重复计数，将每个一致子数组归属到其最小值最靠右的下标 i（令 x = nums[i]）：
// 1) 从左向右扫描，弹出所有按位包含 x 的栈顶，得到左侧最近不按位包含 x 的位置 left[i]；
// 2) 从右向左扫描，弹出所有不等于 x 且按位包含 x 的栈顶，得到右侧最近等于 x 或不按位包含 x 的位置 right。
// 则左端点可选 (left[i], i]，右端点可选 [i, right)，下标 i 的贡献为 (i - left[i]) * (right - i)。
//
// 【图示推演】
// 以 nums = [5, 3, 1, 2] 为例（二进制：101, 011, 001, 010）：
//   i=0(5): left=-1, right=1 -> 贡献 (0-(-1))*(1-0) = 1 ([5])
//   i=1(3): left=0,  right=2 -> 贡献 (1-0)*(2-1) = 1 ([3])
//   i=2(1): 5 和 3 均按位包含 1，故 left=-1, right=3 -> 贡献 (2-(-1))*(3-2) = 3 ([1],[3,1],[5,3,1])
//   i=3(2): left=2,  right=4 -> 贡献 (3-2)*(4-3) = 1 ([2])
//   总贡献 = 1 + 1 + 3 + 1 = 6
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个下标在两次单调栈扫描中各入栈、出栈至多一次。
// 空间复杂度：O(n)，用于存储 left 数组和单调栈 stk。
// ============================================================================
// clang-format on

class Solution {
    public long countConsistent(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        Arrays.fill(left, -1);
        Deque<Integer> stk = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            int x = nums[i];
            // 从左向右扫描：弹出所有按位包含 x 的下标，栈顶即为左侧最近不按位包含 x 的位置
            while (!stk.isEmpty() && (nums[stk.peek()] & x) == x) {
                stk.pop();
            }
            if (!stk.isEmpty()) {
                left[i] = stk.peek();
            }
            stk.push(i);
        }

        stk.clear();
        long ans = 0;
        for (int i = n - 1; i >= 0; i--) {
            int x = nums[i];
            // 从右向左扫描：弹出不等于 x 且按位包含 x 的下标，确保 i 为最小值最右出现位置
            while (!stk.isEmpty() && nums[stk.peek()] != x && (nums[stk.peek()] & x) == x) {
                stk.pop();
            }
            int right = stk.isEmpty() ? n : stk.peek();
            stk.push(i);
            // 累加当前下标 i 作为最右最小值时对应的一致子数组个数
            ans += (long) (i - left[i]) * (right - i);
        }
        return ans;
    }
}