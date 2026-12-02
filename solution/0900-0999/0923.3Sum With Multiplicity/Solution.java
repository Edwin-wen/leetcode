// clang-format off
// ============================================================================
// 923. 三数之和的多种可能 - 方法一：计数 + 枚举
//
// 【算法思路】
// 1. 由于 0 <= arr[i] <= 100，先用长度为 101 的计数数组 cnt（或哈希表）统计 arr 中所有元素的出现次数。
// 2. 从左到右枚举中间下标 j：先将 cnt[arr[j]] 减 1，此时 cnt 中恰好只剩下标严格大于 j 的元素计数。
// 3. 再枚举左侧下标 i ∈ [0, j - 1]，计算所需第三个数 c = target - arr[i] - arr[j]；若 c ∈ [0, 100]，将 cnt[c] 累加到答案并取模 10^9 + 7。
//
// 【图示推演】
// 以 arr = [1, 1, 2, 2], target = 5 为例（初始 cnt = {1:2, 2:2}）：
//   j=0 (1): cnt={1:1, 2:2}, 无 i < 0
//   j=1 (1): cnt={1:0, 2:2}, i=0(1) -> c=3 -> cnt[3]=0
//   j=2 (2): cnt={1:0, 2:1}, i=0(1)->c=2(cnt[2]=1), i=1(1)->c=2(cnt[2]=1) -> ans=2
//   j=3 (2): cnt={1:0, 2:0} -> 无新增，最终 ans = 2。
//
// 【复杂度分析】
// - 时间复杂度：O(n^2)，两层循环枚举 (j, i)，内层 O(1) 查询第三个数计数。
// - 空间复杂度：O(C)，C = 101 为值域大小。
// ============================================================================
// clang-format on

class Solution {
    public int threeSumMulti(int[] arr, int target) {
        final int mod = (int) 1e9 + 7;
        int[] cnt = new int[101];
        for (int x : arr) {
            ++cnt[x];
        }
        int n = arr.length;
        int ans = 0;
        for (int j = 0; j < n; ++j) {
            // 移除当前 arr[j]，保证 cnt 仅统计右侧下标 k > j 的元素
            --cnt[arr[j]];
            for (int i = 0; i < j; ++i) {
                // 枚举左侧 arr[i]，计算所需的第三个数 c
                int c = target - arr[i] - arr[j];
                if (c >= 0 && c < cnt.length) {
                    // 累加右侧满足条件的 k 的个数并取模
                    ans = (ans + cnt[c]) % mod;
                }
            }
        }
        return ans;
    }
}