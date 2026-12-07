// clang-format off
// ============================================================================
// 2601. 质数减法运算 - 方法一：预处理质数 + 二分查找
//
// 【题目描述】
// 给你一个下标从 0 开始的整数数组 nums ，数组长度为 n 。
//
// 你可以执行无限次下述运算：
//
// - 选择一个之前未选过的下标 i ，并选择一个 严格小于 nums[i] 的质数 p ，从 nums[i] 中减去 p 。
//
// 如果你能通过上述运算使得 nums 成为严格递增数组，则返回 true ；否则返回 false 。
//
// 严格递增数组 中的每个元素都严格大于其前面的元素。
//
// 示例 1：
//
// 输入：nums = [4,9,6,10]
// 输出：true
// 解释：
// 在第一次运算中：选择 i = 0 和 p = 3 ，然后从 nums[0] 减去 3 ，nums 变为 [1,9,6,10] 。
// 在第二次运算中：选择 i = 1 和 p = 7 ，然后从 nums[1] 减去 7 ，nums 变为 [1,2,6,10] 。
// 第二次运算后，nums 按严格递增顺序排序，因此答案为 true 。
//
// 示例 2：
//
// 输入：nums = [6,8,11,12]
// 输出：true
// 解释：nums 从一开始就按严格递增顺序排序，因此不需要执行任何运算。
//
// 示例 3：
//
// 输入：nums = [5,8,3]
// 输出：false
// 解释：可以证明，执行运算无法使 nums 按严格递增顺序排序，因此答案是 false 。
//
// 提示：
//
// - 1 <= nums.length <= 1000
//
// - 1 <= nums[i] <= 1000
//
// - nums.length == n
//
// 【算法思路】
// 1. 先预处理出 1000 以内（或 max(nums) 以内）的所有质数，按升序存入列表 p。
// 2. 从右向左贪心遍历数组：保持右侧元素尽可能大以留给左侧更大空间；若 nums[i] < nums[i + 1] 则无需操作。
// 3. 若 nums[i] >= nums[i + 1]，需减去一个严格大于 nums[i] - nums[i + 1] 且严格小于 nums[i] 的最小质数，在 p 中二分查找该最小质数，若不存在则返回 false。
//
// 【图示推演】
// 示例: nums = [4, 9, 6, 10]
// i=2: nums[2]=6 < 10，跳过
// i=1: nums[1]=9 >= 6，需减 > 3 的最小质数 -> p=5 < 9，nums[1] 变为 4
// i=0: nums[0]=4 >= 4，需减 > 0 的最小质数 -> p=2 < 4，nums[0] 变为 2 -> [2, 4, 6, 10]，返回 true
//
// 【复杂度分析】
// 时间复杂度：O(M * sqrt(M) + n log M)，空间复杂度：O(M)，其中 M = max(nums) <= 1000。
// ============================================================================
// clang-format on

class Solution {
    public boolean primeSubOperation(int[] nums) {
        List<Integer> p = new ArrayList<>();
        // 预处理 1000 以内的升序质数表
        for (int i = 2; i <= 1000; ++i) {
            boolean ok = true;
            for (int j : p) {
                if (i % j == 0) {
                    ok = false;
                    break;
                }
            }
            if (ok) {
                p.add(i);
            }
        }
        int n = nums.length;
        for (int i = n - 2; i >= 0; --i) {
            if (nums[i] < nums[i + 1]) {
                continue;
            }
            // 二分查找严格大于 nums[i] - nums[i+1] 的最小质数
            int j = search(p, nums[i] - nums[i + 1]);
            if (j == p.size() || p.get(j) >= nums[i]) {
                return false;
            }
            nums[i] -= p.get(j);
        }
        return true;
    }

    // 实现 upper_bound 查找第一个大于 x 的质数下标
    private int search(List<Integer> nums, int x) {
        int l = 0, r = nums.size();
        while (l < r) {
            int mid = (l + r) >> 1;
            if (nums.get(mid) > x) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }
}