// clang-format off
// ============================================================================
// 3264. K 次乘运算后的最终数组 I - 方法一：优先队列（小根堆）+ 模拟
// 【算法思路】
// 每次操作需要找到当前数组中的最小值（若存在多个最小值则取下标最小者），将其乘以 multiplier。
// 使用小根堆维护所有元素下标，比较器以 nums[i] 为第一关键字、下标 i 为第二关键字。循环 k 次：弹出堆顶下标 i，将 nums[i] 乘以 multiplier 后重新入堆即可。
// 【图示推演】
// 以 nums = [2, 1, 3, 5, 6], k = 5, multiplier = 2 为例：
// 1) 最小 nums[1]=1 -> 变为 2: [2, 2, 3, 5, 6]
// 2) 最小 nums[0]=2 (下标更小) -> 变为 4: [4, 2, 3, 5, 6]
// 3) 最小 nums[1]=2 -> 4；4) nums[2]=3 -> 6；5) nums[0]=4 -> 8，最终 [8, 4, 6, 5, 6]。
// 【复杂度分析】
// 时间复杂度 O((n + k) log n)，空间复杂度 O(n)，其中 n 为数组 nums 的长度。
// ============================================================================
// clang-format on

class Solution {
    public int[] getFinalState(int[] nums, int k, int multiplier) {
        PriorityQueue<Integer> pq
            // 按 nums[i] 升序、下标 i 升序构建小根堆
            = new PriorityQueue<>((i, j) -> nums[i] - nums[j] == 0 ? i - j : nums[i] - nums[j]);
        for (int i = 0; i < nums.length; i++) {
            pq.offer(i);
        }
        while (k-- > 0) {
            int i = pq.poll();
            // 取出最小元素下标，乘以 multiplier 后重新入堆
            nums[i] *= multiplier;
            pq.offer(i);
        }
        return nums;
    }
}
