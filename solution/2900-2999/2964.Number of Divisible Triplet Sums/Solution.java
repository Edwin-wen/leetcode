// clang-format off
// ============================================================================
// 2964. 可被整除的三元组数量 - 方法一：哈希表 + 枚举
//
// 【算法思路】
// 将三重循环优化为 O(n^2)：固定中间下标 j 和右侧下标 k (j < k)，同时用哈希表 cnt 维护所有满足 i < j 的 nums[i] % d 的出现次数。
// 要使 (nums[i] + nums[j] + nums[k]) % d == 0，所需的余数补数为 x = (d - (nums[j] + nums[k]) % d) % d，直接将 cnt[x] 累加进答案。
// 内层枚举完所有 k 后，再将 nums[j] % d 存入哈希表 cnt，严格保证下标顺序 i < j < k。
//
// 【图示推演】
// 以 nums = [3, 3, 4, 7, 8], d = 5 为例：
//   j=0(3): cnt 为空 -> 结束后存入 cnt[3]=1
//   j=1(3): k=2(4) -> (3+4)%5=2, 补数 x=3, ans += cnt[3]=1 -> 存入 cnt[3]=2
//   j=2(4): k=4(8) -> (4+8)%5=2, 补数 x=3, ans += cnt[3]=2 -> ans=3
//   后续无新匹配 -> 最终返回 3
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，枚举所有 (j, k) 对并 O(1) 查询哈希表。
// 空间复杂度：O(min(n, d))，哈希表存储不同余数的出现次数。
// ============================================================================
// clang-format on

class Solution {
    public int divisibleTripletCount(int[] nums, int d) {
        Map<Integer, Integer> cnt = new HashMap<>();
        int ans = 0, n = nums.length;
        for (int j = 0; j < n; ++j) {
            for (int k = j + 1; k < n; ++k) {
                // 计算使三数和被 d 整除所需的左侧余数补数 x
                int x = (d - (nums[j] + nums[k]) % d) % d;
                ans += cnt.getOrDefault(x, 0);
            }
            // 在当前 j 处理完后记入哈希表，保证 i < j < k
            cnt.merge(nums[j] % d, 1, Integer::sum);
        }
        return ans;
    }
}