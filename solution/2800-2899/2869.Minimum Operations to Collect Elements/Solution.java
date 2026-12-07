// clang-format off
// ============================================================================
// 2869. 收集元素的最少操作次数 - 方法一：逆序遍历
//
// 【算法思路】
// 每次操作只能删除数组末尾元素，因此最少操作次数等于从右向左首次集齐 1..k 所有元素时经过的长度。
// 使用布尔数组 isAdded 记录 1..k 中哪些数字已被收集，count 统计已收集的不同目标数字个数。
// 从下标 n-1 逆序遍历，忽略大于 k 或已收集的数；当 count 达到 k 时，操作次数即为 n - i。
//
// 【图示推演】
// 示例：nums = [3, 1, 5, 4, 2], k = 2, n = 5
// i=4: nums[4]=2 <= 2，收集 2，count=1
// i=3: nums[3]=4 > 2，跳过
// i=2: nums[2]=5 > 2，跳过
// i=1: nums[1]=1 <= 2，收集 1，count=2 == k => 返回 n - i = 5 - 1 = 4
//
// 【复杂度分析】
// - 时间复杂度 O(n)，逆序最多遍历整个数组一次。
// - 空间复杂度 O(k)（C++ 版本为 O(n)），用于布尔标记数组。
// ============================================================================
// clang-format on

class Solution {
    public int minOperations(List<Integer> nums, int k) {
        boolean[] isAdded = new boolean[k];
        int n = nums.size();
        int count = 0;
        for (int i = n - 1;; i--) {
            // 忽略超过 k 或已经收集过的目标元素
            if (nums.get(i) > k || isAdded[nums.get(i) - 1]) {
                continue;
            }
            // 标记当前目标元素已被收集
            isAdded[nums.get(i) - 1] = true;
            count++;
            if (count == k) {
                // 集齐 1..k 后，返回操作次数 n - i
                return n - i;
            }
        }
    }
}