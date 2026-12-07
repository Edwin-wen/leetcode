// clang-format off
// ============================================================================
// 3086. 拾起 K 个 1 需要的最少行动次数 - 方法一：贪心 + 前缀和 + 二分查找
//
// 【算法思路】
// 1. 预处理 1 的个数前缀和 cnt 和 1 的下标前缀和 s，枚举 Alice 的站立位置 i（1-based）。
// 2. 贪心按代价从小到大拾取 1：先免费拿走位置 i 的 1（代价 0），再拿相邻位置 i-1、i+1 的 1（每个代价 1），再尽可能用 maxChanges 在邻位造 1 并移过来（每个代价 2）。
// 3. 若仍需 need 个 1，则必从距离 >= 2 的位置移动而来；二分搜索最小半径 mid，使区间 [i-mid, i-2] 与 [i+2, i+mid] 内 1 的总数 >= need，用前缀和 O(1) 算出移动总步数并更新答案。
//
// 【图示推演】
// 以 nums = [1,1,0,0,0,1,1,0,0,1], k = 3, maxChanges = 1 为例：
// 枚举站立位置 i = 2（0-based 下标 1，nums[1]=1）：
// 自身免费拿 1 个（need=2, t=0）；左邻 i=1 为 1，花 1 步拿走（need=1, t=1）
// 剩余 need=1 <= maxChanges=1，用 1 次造 1 + 1 次移动花 2 步拿走（need=0, t=3）
// 遍历所有 i 后最小行动次数为 3。
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为数组长度，枚举站立位置 O(n)，每次二分半径 O(log n)。
// 空间复杂度：O(n)，用于存储个数前缀和 cnt 与下标前缀和 s。
// ============================================================================
// clang-format on

class Solution {
    public long minimumMoves(int[] nums, int k, int maxChanges) {
        int n = nums.length;
        int[] cnt = new int[n + 1];
        long[] s = new long[n + 1];
        for (int i = 1; i <= n; ++i) {
            // 预处理 1 的个数前缀和 cnt 与下标前缀和 s
            cnt[i] = cnt[i - 1] + nums[i - 1];
            s[i] = s[i - 1] + i * nums[i - 1];
        }
        long ans = Long.MAX_VALUE;
        for (int i = 1; i <= n; ++i) {
            long t = 0;
            int need = k - nums[i - 1];
            // 优先拿取左右相邻位置的 1（每个代价 1）
            for (int j = i - 1; j <= i + 1; j += 2) {
                if (need > 0 && 1 <= j && j <= n && nums[j - 1] == 1) {
                    --need;
                    ++t;
                }
            }
            // 贪心消耗 maxChanges 在邻位造 1 并移入（每个代价 2）
            int c = Math.min(need, maxChanges);
            need -= c;
            t += c * 2;
            if (need <= 0) {
                ans = Math.min(ans, t);
                continue;
            }
            int l = 2, r = Math.max(i - 1, n - i);
            // 二分最小半径 mid，用前缀和 O(1) 统计并计算移动步数
            while (l <= r) {
                int mid = (l + r) >> 1;
                int l1 = Math.max(1, i - mid), r1 = Math.max(0, i - 2);
                int l2 = Math.min(n + 1, i + 2), r2 = Math.min(n, i + mid);
                int c1 = cnt[r1] - cnt[l1 - 1];
                int c2 = cnt[r2] - cnt[l2 - 1];
                if (c1 + c2 >= need) {
                    long t1 = 1L * c1 * i - (s[r1] - s[l1 - 1]);
                    long t2 = s[r2] - s[l2 - 1] - 1L * c2 * i;
                    ans = Math.min(ans, t + t1 + t2);
                    r = mid - 1;
                } else {
                    l = mid + 1;
                }
            }
        }
        return ans;
    }
}