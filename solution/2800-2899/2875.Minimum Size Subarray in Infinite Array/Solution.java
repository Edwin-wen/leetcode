// clang-format off
// ============================================================================
// 2875. 无限数组的最短子数组 - 方法一：前缀和 + 哈希表
//
// 【题目描述】
// 给你一个下标从 0 开始的数组 nums 和一个整数 target 。
//
// 下标从 0 开始的数组 infinite_nums 是通过无限地将 nums 的元素追加到自己之后生成的。
//
// 请你从 infinite_nums 中找出满足 元素和 等于 target 的 最短 子数组，并返回该子数组的长度。如果不存在满足条件的子数组，返回 -1 。
//
// 示例 1：
//
// 输入：nums = [1,2,3], target = 5
// 输出：2
// 解释：在这个例子中 infinite_nums = [1,2,3,1,2,3,1,2,...] 。
// 区间 [1,2] 内的子数组的元素和等于 target = 5 ，且长度 length = 2 。
// 可以证明，当元素和等于目标值 target = 5 时，2 是子数组的最短长度。
//
// 示例 2：
//
// 输入：nums = [1,1,1,2,3], target = 4
// 输出：2
// 解释：在这个例子中 infinite_nums = [1,1,1,2,3,1,1,1,2,3,1,1,...].
// 区间 [4,5] 内的子数组的元素和等于 target = 4 ，且长度 length = 2 。
// 可以证明，当元素和等于目标值 target = 4 时，2 是子数组的最短长度。
//
// 示例 3：
//
// 输入：nums = [2,4,6,8], target = 3
// 输出：-1
// 解释：在这个例子中 infinite_nums = [2,4,6,8,2,4,6,8,...] 。
// 可以证明，不存在元素和等于目标值 target = 3 的子数组。
//
// 提示：
//
// - 1 <= nums.length <= 10^5
//
// - 1 <= nums[i] <= 10^5
//
// - 1 <= target <= 10^9
//
// 【算法思路】
// 设数组 nums 的总和为 s。若 target > s，先扣除 floor(target / s) 个完整周期（长度贡献 a = n * floor(target / s)），将余数化归到 [0, s)。
// 余数 target 在无限数组中的最短子数组只有两种形态：完全落在单周期内（和为 target），或跨越周期边界（等价于单周期内挖去一段和为 s - target 的最长子数组）。
// 遍历单周期并维护前缀和 pre 及哈希表 pos（记录每个前缀和最后出现位置，使用 64 位整数防溢出），同时查询 pre - target 与 pre - (s - target) 更新最短额外长度 b。
//
// 【图示推演】
// 示例：nums = [1, 1, 1, 2, 3], target = 4 => s = 8, a = 0
// s - target = 4；pos 初始 {0: -1}
// i=0: pre=1 -> pos[1]=0
// i=1: pre=2 -> pos[2]=1
// i=2: pre=3 -> pos[3]=2
// i=3: pre=5 -> pre-4=1 在 pos(0)，子数组长度 3-0=3；补段长度 5-(3-0)=2 => b=2
// 最终返回 a + b = 2（对应跨边界子数组 [3, 1]）
//
// 【复杂度分析】
// - 时间复杂度：O(n)，单次遍历数组并进行 O(1) 哈希表查询。
// - 空间复杂度：O(n)，哈希表存储前缀和到下标的映射。
// ============================================================================
// clang-format on

class Solution {
    public int minSizeSubarray(int[] nums, int target) {
        long s = Arrays.stream(nums).asLongStream().sum();
        int n = nums.length;
        int a = 0;
        if (target > s) {
            // 扣除完整周期的长度贡献，并将 target 缩减到 [0, s)
            a = n * (target / (int) s);
            target -= target / s * s;
        }
        if (target == s) {
            return n;
        }
        Map<Long, Integer> pos = new HashMap<>();
        pos.put(0L, -1);
        long pre = 0;
        int b = 1 << 30;
        for (int i = 0; i < n; ++i) {
            pre += nums[i];
            // 查找单周期内和为 target 的最短子数组
            if (pos.containsKey(pre - target)) {
                b = Math.min(b, i - pos.get(pre - target));
            }
            // 查找和为 s - target 的子数组，其补集对应跨周期子数组
            if (pos.containsKey(pre - (s - target))) {
                b = Math.min(b, n - (i - pos.get(pre - (s - target))));
            }
            pos.put(pre, i);
        }
        return b == 1 << 30 ? -1 : a + b;
    }
}