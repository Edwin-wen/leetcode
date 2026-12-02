// clang-format off
// ============================================================================
// 2601. 质数减法运算 - 方法一：预处理质数 + 二分查找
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