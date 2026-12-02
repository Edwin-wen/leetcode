// clang-format off
// ============================================================================
// 503. 下一个更大元素 II - 方法一：单调栈 + 展开循环数组
//
// 【算法思路】
// 为处理循环数组的「绕回」查询，可将数组虚拟拼接为长度 2n，从下标 2n - 1 倒序遍历至 0，通过 j = i % n 映射回原下标。
// 维护一个从栈顶到栈底单调递增的栈 stk：每遇到 nums[j]，弹出栈顶所有 <= nums[j] 的元素；若栈非空，栈顶即为 nums[j] 的下一个更大元素，最后将 nums[j] 压栈。
//
// 【图示推演】
// 以 nums = [1, 2, 1] (n = 3) 倒序扫描 i = 5..0：
// i=5..3（第 2 遍先热身建栈）：i=5(1) 栈空; i=4(2) 弹1, stk=[2]; i=3(1) 栈顶2 -> ans[0]=2, stk=[2,1]
// i=2(1)：弹1, 栈顶2 -> ans[2]=2, stk=[2,1]
// i=1(2)：弹1,2 栈空 -> ans[1]=-1; i=0(1)：栈顶2 -> ans[0]=2 -> 返回 [2,-1,2]
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)。
// ============================================================================
// clang-format on

class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        Arrays.fill(ans, -1);
        Deque<Integer> stk = new ArrayDeque<>();
        // 从 2n - 1 倒序扫至 0，通过 i % n 访问循环数组
        for (int i = n * 2 - 1; i >= 0; --i) {
            int j = i % n;
            // 弹出栈顶所有 <= nums[j] 的无效候选
            while (!stk.isEmpty() && stk.peek() <= nums[j]) {
                stk.pop();
            }
            // 栈非空时将栈顶记为 ans[j]，随后压入当前值
            if (!stk.isEmpty()) {
                ans[j] = stk.peek();
            }
            stk.push(nums[j]);
        }
        return ans;
    }
}