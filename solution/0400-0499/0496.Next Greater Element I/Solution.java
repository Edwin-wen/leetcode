// clang-format off
// ============================================================================
// 496. 下一个更大元素 I - 方法一：单调栈 + 哈希表
//
// 【算法思路】
// nums1 是 nums2 的子集且元素互不相同，先从右向左遍历 nums2，维护一个从栈顶到栈底严格递增的单调栈 stk。
// 对于当前元素 x，弹出栈中所有小于 x 的元素后，若栈非空则栈顶即为 x 右侧首个更大元素，存入哈希表 d；随后将 x 压栈，最后遍历 nums1 查表作答。
//
// 【图示推演】
// 以 nums2 = [1, 3, 4, 2] 从右向左扫描：
// x=2：栈空 -> d[2]=-1，入栈 [2]
// x=4：弹出 2，栈空 -> d[4]=-1，入栈 [4]
// x=3：栈顶 4 > 3 -> d[3]=4，入栈 [4, 3]
// x=1：栈顶 3 > 1 -> d[1]=3，入栈 [4, 3, 1] -> 按 nums1=[4,1,2] 查表得 [-1,3,-1]
//
// 【复杂度分析】
// 时间复杂度 O(m + n)，空间复杂度 O(n)，其中 m 和 n 分别为 nums1 和 nums2 的长度。
// ============================================================================
// clang-format on

class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Deque<Integer> stk = new ArrayDeque<>();
        int m = nums1.length, n = nums2.length;
        Map<Integer, Integer> d = new HashMap(n);
        for (int i = n - 1; i >= 0; --i) {
            int x = nums2[i];
            // 单调栈退栈，清除不可能成为左侧元素答案的较小值
            while (!stk.isEmpty() && stk.peek() < x) {
                stk.pop();
            }
            // 记录当前元素 x 对应的右侧首个更大元素到映射表
            if (!stk.isEmpty()) {
                d.put(x, stk.peek());
            }
            stk.push(x);
        }
        int[] ans = new int[m];
        for (int i = 0; i < m; ++i) {
            // 查询 nums1 各元素的下一个更大元素，默认返回 -1
            ans[i] = d.getOrDefault(nums1[i], -1);
        }
        return ans;
    }
}
