// clang-format off
// ============================================================================
// 3761. 镜像对之间最小绝对距离 - 方法一：哈希表
//
// 【题目描述】
// 给你一个整数数组 nums。
//
// 镜像对 是指一对满足下述条件的下标 (i, j)：
//
// - 0 <= i < j < nums.length，并且
//
// - reverse(nums[i]) == nums[j]，其中 reverse(x) 表示将整数 x 的数字反转后形成的整数。反转后会忽略前导零，例如 reverse(120) = 21。
//
// 返回任意镜像对的下标之间的 最小绝对距离。下标 i 和 j 之间的绝对距离为 abs(i - j)。
//
// 如果不存在镜像对，返回 -1。
//
// 示例 1：
//
// 输入： nums = [12,21,45,33,54]
//
// 输出： 1
//
// 解释：
//
// 镜像对为：
//
// - (0, 1)，因为 reverse(nums[0]) = reverse(12) = 21 = nums[1]，绝对距离为 abs(0 - 1) = 1。
//
// - (2, 4)，因为 reverse(nums[2]) = reverse(45) = 54 = nums[4]，绝对距离为 abs(2 - 4) = 2。
//
// 所有镜像对中的最小绝对距离是 1。
//
// 示例 2：
//
// 输入： nums = [120,21]
//
// 输出： 1
//
// 解释：
//
// 只有一个镜像对 (0, 1)，因为 reverse(nums[0]) = reverse(120) = 21 = nums[1]。
//
// 最小绝对距离是 1。
//
// 示例 3：
//
// 输入： nums = [21,120]
//
// 输出： -1
//
// 解释：
//
// 数组中不存在镜像对。
//
// 提示：
//
// - 1 <= nums.length <= 10^5
//
// - 1 <= nums[i] <= 10^9
//
// 【算法思路】
// 镜像对要求 i < j 且 reverse(nums[i]) == nums[j]，为了使距离 j - i 最小，对于每个右侧元素 nums[j]，只需找到满足 reverse(nums[i]) == nums[j] 的最大下标 i。
// 从左到右遍历数组，用哈希表 pos 记录每个「反转值」最近一次出现对应的原下标。
// 遍历到下标 i、值 x = nums[i] 时：先查询 x 是否在 pos 中，若存在则用 i - pos[x] 更新最小距离；随后将 pos[reverse(x)] 更新为当前下标 i，供后续元素匹配。
//
// 【图示推演】
// 以 nums = [12, 21, 45, 33, 54] 为例：
// i=0, x=12: pos 无 12 -> 存入 pos[21] = 0
// i=1, x=21: 命中 pos[21]=0 -> ans = min(6, 1-0) = 1; 存入 pos[12] = 1
// i=2, x=45: pos 无 45 -> 存入 pos[54] = 2
// i=3, x=33: pos 无 33 -> 存入 pos[33] = 3
// i=4, x=54: 命中 pos[54]=2 -> ans = min(1, 4-2) = 1; 存入 pos[45] = 4
// 最终返回最小距离 1。
//
// 【复杂度分析】
// 时间复杂度：O(n log M)，其中 n 为数组长度，M 为数组元素最大值，单次反转数字需 O(log M)。
// 空间复杂度：O(n)，哈希表最多存储 n 个键值对。
// ============================================================================
// clang-format on

class Solution {
    public int minMirrorPairDistance(int[] nums) {
        int n = nums.length;
        // pos 记录反转后等于某值的元素最近一次出现的下标
        Map<Integer, Integer> pos = new HashMap<>(n);
        int ans = n + 1;
        for (int i = 0; i < n; ++i) {
            if (pos.containsKey(nums[i])) {
                // 存在匹配的镜像下标，更新最小距离
                ans = Math.min(ans, i - pos.get(nums[i]));
            }
            // 更新当前元素反转值的最新下标
            pos.put(reverse(nums[i]), i);
        }
        return ans > n ? -1 : ans;
    }

    private int reverse(int x) {
        int y = 0;
        for (; x > 0; x /= 10) {
            // 逐位取余构造整数 x 的十进制反转结果
            y = y * 10 + x % 10;
        }
        return y;
    }
}
