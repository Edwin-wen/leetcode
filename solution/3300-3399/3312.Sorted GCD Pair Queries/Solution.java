// clang-format off
// ============================================================================
// 3312. 查询排序后的最大公约数 - 方法一：预处理 + 前缀和 + 二分查找
// 【题目描述】
// 给你一个长度为 n 的整数数组 nums 和一个整数数组 queries 。
//
// gcdPairs 表示数组 nums 中所有满足 0 <= i < j < n 的数对 (nums[i], nums[j]) 的 最大公约数 升序 排列构成的数组。
//
// 对于每个查询 queries[i] ，你需要找到 gcdPairs 中下标为 queries[i] 的元素。
//
// 请你返回一个整数数组 answer ，其中 answer[i] 是 gcdPairs[queries[i]] 的值。
//
// gcd(a, b) 表示 a 和 b 的 最大公约数 。
//
// 示例 1：
//
// 输入：nums = [2,3,4], queries = [0,2,2]
//
// 输出：[1,2,2]
//
// 解释：
//
// gcdPairs = [gcd(nums[0], nums[1]), gcd(nums[0], nums[2]), gcd(nums[1], nums[2])] = [1, 2, 1].
//
// 升序排序后得到 gcdPairs = [1, 1, 2] 。
//
// 所以答案为 [gcdPairs[queries[0]], gcdPairs[queries[1]], gcdPairs[queries[2]]] = [1, 2, 2] 。
//
// 示例 2：
//
// 输入：nums = [4,4,2,1], queries = [5,3,1,0]
//
// 输出：[4,2,1,1]
//
// 解释：
//
// gcdPairs 升序排序后得到 [1, 1, 1, 2, 2, 4] 。
//
// 示例 3：
//
// 输入：nums = [2,2], queries = [0,0]
//
// 输出：[2,2]
//
// 解释：
//
// gcdPairs = [2] 。
//
// 提示：
//
// - 2 <= n == nums.length <= 10^5
//
// - 1 <= nums[i] <= 5 * 10^4
//
// - 1 <= queries.length <= 10^5
//
// - 0 <= queries[i] < n * (n - 1) / 2
//
// 【算法思路】
// 令 mx = max(nums)，先统计每个数的频次 cnt[x]。倒序枚举公约数 i（从 mx 到 1）：累加所有 i 的倍数的总频次 v，则最大公约数为 i 的倍数的数对共有 v * (v - 1) / 2 对；再容斥减去 cntG[2i], cntG[3i], ...，即得最大公约数恰好为 i 的数对个数 cntG[i]。
// 对 cntG 求前缀和后，cntG[i] 表示所有 GCD <= i 的数对总数。对每个查询 q，二分查找第一个严格大于 q 的位置（upper_bound / bisect_right）即为排序后第 q 个数对的 GCD。
// 【图示推演】
// nums = [2, 3, 4], mx = 4, cnt = {2:1, 3:1, 4:1}
// 倒序容斥: i=4 -> v=1, cntG[4]=0; i=3 -> v=1, cntG[3]=0; i=2 -> v=2, cntG[2]=1; i=1 -> v=3, cntG[1]=3-1=2
// 前缀和 cntG = [0, 2, 3, 3, 3]
// queries = [0, 2, 2] -> upper_bound(0)=1, upper_bound(2)=2, upper_bound(2)=2 => [1, 2, 2]
// 【复杂度分析】
// 时间复杂度：O(n + (M + q) log M)，其中 n = len(nums)，M = max(nums)，q = len(queries)，调和级数枚举为 O(M log M)。
// 空间复杂度：O(M)，用于存储频次数组 cnt 和 GCD 计数数组 cntG。
// ============================================================================
// clang-format on

class Solution {
    public int[] gcdValues(int[] nums, long[] queries) {
        int mx = Arrays.stream(nums).max().getAsInt();
        int[] cnt = new int[mx + 1];
        long[] cntG = new long[mx + 1];
        for (int x : nums) {
            ++cnt[x];
        }
        // 倒序容斥计算最大公约数恰好等于 i 的数对数量 cntG[i]
        for (int i = mx; i > 0; --i) {
            int v = 0;
            for (int j = i; j <= mx; j += i) {
                v += cnt[j];
                cntG[i] -= cntG[j];
            }
            cntG[i] += 1L * v * (v - 1) / 2;
        }
        // 将 cntG 原地转为前缀和数组
        for (int i = 2; i <= mx; ++i) {
            cntG[i] += cntG[i - 1];
        }
        int m = queries.length;
        int[] ans = new int[m];
        for (int i = 0; i < m; ++i) {
            ans[i] = search(cntG, queries[i]);
        }
        return ans;
    }

    // 二分查找前缀和数组中第一个严格大于 x 的下标
    private int search(long[] nums, long x) {
        int n = nums.length;
        int l = 0, r = n;
        while (l < r) {
            int mid = l + r >> 1;
            if (nums[mid] > x) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }
}
