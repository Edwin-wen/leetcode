// clang-format off
// ============================================================================
// 974. 和可被 K 整除的子数组 - 方法一：前缀和 + 哈希表同余计数
//
// 【算法思路】
// 子数组 nums[i..j] 的元素和可被 k 整除，等价于两前缀和满足 (P[j] - P[i-1]) % k == 0，即 P[j] 与 P[i-1] 模 k 同余。
// 从左到右累加前缀和模 k 的非负余数 s（负数取模需通过 ((s + x) % k + k) % k 修正到 [0, k-1]）。
// 用哈希表 cnt 记录各余数已出现的次数（初始 cnt[0] = 1 对应空前缀）。每步先将 cnt[s] 累加进答案，再将 cnt[s] 加一。
//
// 【图示推演】
// 以 nums = [4, 5, 0, -2, -3, 1], k = 5 为例（初始 cnt={0:1}, ans=0）：
//   x=4:  s=4 -> ans+=cnt[4](0)=0, cnt[4]=1
//   x=5:  s=4 -> ans+=cnt[4](1)=1, cnt[4]=2
//   x=0:  s=4 -> ans+=cnt[4](2)=3, cnt[4]=3
//   x=-2: s=2 -> ans+=cnt[2](0)=3, cnt[2]=1
//   x=-3: s=4 -> ans+=cnt[4](3)=6, cnt[4]=4
//   x=1:  s=0 -> ans+=cnt[0](1)=7, cnt[0]=2
//   最终 ans = 7。
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(min(n, k))，其中 n 为数组长度。
// ============================================================================
// clang-format on

class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        Map<Integer, Integer> cnt = new HashMap<>();
        // 空前缀余数为 0，提前写入计数 1
        cnt.put(0, 1);
        int ans = 0, s = 0;
        for (int x : nums) {
            // 加 k 再取模，消除负数取余为负的影响
            s = ((s + x) % k + k) % k;
            // 统计与当前余数相同的历史前缀次数并累加入答案
            ans += cnt.getOrDefault(s, 0);
            cnt.merge(s, 1, Integer::sum);
        }
        return ans;
    }
}