// clang-format off
// ============================================================================
// 3346. 执行操作后元素的最高频率 I - 方法一：有序差分数组
// 【题目描述】
// 给你一个整数数组 nums 和两个整数 k 和 numOperations 。
//
// 你必须对 nums 执行 操作 numOperations 次。每次操作中，你可以：
//
// - 选择一个下标 i ，它在之前的操作中 没有 被选择过。
//
// - 将 nums[i] 增加范围 [-k, k] 中的一个整数。
//
// 在执行完所有操作以后，请你返回 nums 中出现 频率最高 元素的出现次数。
//
// 一个元素 x 的 频率 指的是它在数组中出现的次数。
//
// 示例 1：
//
// 输入：nums = [1,4,5], k = 1, numOperations = 2
//
// 输出：2
//
// 解释：
//
// 通过以下操作得到最高频率 2 ：
//
// - 将 nums[1] 增加 0 ，nums 变为 [1, 4, 5] 。
//
// - 将 nums[2] 增加 -1 ，nums 变为 [1, 4, 4] 。
//
// 示例 2：
//
// 输入：nums = [5,11,20,20], k = 5, numOperations = 1
//
// 输出：2
//
// 解释：
//
// 通过以下操作得到最高频率 2 ：
//
// - 将 nums[1] 增加 0 。
//
// 提示：
//
// - 1 <= nums.length <= 10^5
//
// - 1 <= nums[i] <= 10^5
//
// - 0 <= k <= 10^5
//
// - 0 <= numOperations <= nums.length
//
// 【算法思路】
// 每个元素 x 经过一次操作可变成区间 [x - k, x + k] 内的任意整数；若目标值 y 被 s 个这样的区间覆盖，其中原本就等于 y 的有 cnt[y] 个（无需消耗操作次数），其余 s - cnt[y] 个最多只能修改 numOperations 个。
// 因此以 y 为目标时能达到的最大频率为 min(s, cnt[y] + numOperations)。
// 使用有序映射 d 做差分：对每个 x 在 d[x - k] 加 1、d[x + k + 1] 减 1，并在 d[x] 处插入 0 确保原数组元素被枚举到；按键升序累加前缀和 s 并更新最大频率。
// 【图示推演】
// 示例：nums = [1, 4, 5], k = 1, numOperations = 2
// 区间：[0,2], [3,5], [4,6]；差分关键点：0(+1), 1(0), 3(+1-1=0), 4(+1), 5(0), 6(-1), 7(-1)
// 扫描到 x=4 时：覆盖数 s = 2，cnt[4] = 1 -> 频率 = min(2, 1 + 2) = 2
// 扫描所有关键点，最大频率为 2
// 【复杂度分析】
// 时间复杂度：O(n log n)，有序映射插入或排序耗时 O(n log n)。
// 空间复杂度：O(n)，哈希表 cnt 与差分映射 d 各存 O(n) 个键值。
// ============================================================================
// clang-format on

class Solution {
    public int maxFrequency(int[] nums, int k, int numOperations) {
        Map<Integer, Integer> cnt = new HashMap<>();
        TreeMap<Integer, Integer> d = new TreeMap<>();
        for (int x : nums) {
            cnt.merge(x, 1, Integer::sum);
            // 确保原数组值 x 出现在有序差分映射中
            d.putIfAbsent(x, 0);
            // 差分标记可变换区间 [x - k, x + k] 的起止点
            d.merge(x - k, 1, Integer::sum);
            d.merge(x + k + 1, -1, Integer::sum);
        }
        int ans = 0, s = 0;
        for (var e : d.entrySet()) {
            int x = e.getKey(), t = e.getValue();
            s += t;
            // 前缀和 s 为覆盖数，与 cnt[x]+numOperations 取较小值更新答案
            ans = Math.max(ans, Math.min(s, cnt.getOrDefault(x, 0) + numOperations));
        }
        return ans;
    }
}
