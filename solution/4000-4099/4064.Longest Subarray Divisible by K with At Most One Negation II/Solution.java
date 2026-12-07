// clang-format off
// ============================================================================
// 4064. 至多一次取反能被 K 整除的最长子数组 II - 方法一：前缀和
// 【题目描述】
// 给你一个整数数组 nums 和一个整数 k。
//
// 如果一个子数组的和能够被 k 整除，或者在 将该子数组中的一个元素取反 后能使和被 k 整除，则称该子数组是 有效的 。
//
// 将一个元素取反意味着将其值 x 替换为 -x。
//
// 返回 最长有效子数组的长度 。如果不存在有效的子数组，则返回 0。
//
// 子数组 是数组中一个连续且非空的元素序列。
//
// 示例 1：
//
// 输入： nums = [4,1,2], k = 3
//
// 输出： 3
//
// 解释：
//
// - 整个数组的和为 7，且 7 % 3 = 1，因此它不能被 k = 3 整除。
//
// - 将 nums[2] = 2 取反，其和变为 4 + 1 − 2 = 3，能够被 k 整除。
//
// - 因此，整个数组是一个有效子数组，其长度为 3。
//
// 示例 2：
//
// 输入： nums = [5,3,4], k = 7
//
// 输出： 2
//
// 解释：
//
// - 整个数组的和为 12，且将其中任何一个元素取反都无法使其和被 7 整除。
//
// - 然而，子数组 [3, 4] 的和为 7，无需任何取反操作即可被 k = 7 整除。
//
// - 因此，最长有效子数组的长度为 2。
//
// 示例 3：
//
// 输入： nums = [2,2,5], k = 6
//
// 输出： 2
//
// 解释：
//
// - 整个数组的和为 9，且将其中任何一个元素取反都无法使其和被 6 整除。
//
// - 子数组 [2, 2] 的和为 4。将其中任意一个元素取反会使其变为 [-2, 2] 或 [2, -2]，这两者的和皆为 0。
//
// - 因此，最长有效子数组的长度为 2。
//
// 提示：
//
// - 1 <= nums.length <= 10^5
//
// - -10^5 <= nums[i] <= 10^5
//
// - 1 <= k <= 3000
//
// 【算法思路】
// 子数组 nums[L..R] 取反其中元素 nums[i] (余数 a = nums[i] % k) 后和能被 k 整除，等价于 p[R+1] ≡ p[L] + 2a (mod k)。固定右端点时，只需记录每个目标余数 t 对应的最小左端点 best[t]。
// 预处理每个余数 q 的首次出现前缀下标 first[q]，按 first[q] 升序排列得到 order。从左到右扫描 i，为每个 a 维护单调指针 pos[a]，将所有满足 first[q] <= i 的左端余数 q 转移到 t = (q + 2a) % k 并更新 best[t]，每对 (a, q) 至多处理一次。
// 【图示推演】
// 示例: nums = [4, 1, 2], k = 3 -> 前缀余数 p = [0, 1, 2, 1]
// 首次出现: first[0]=0, first[1]=1, first[2]=2 -> order = [0, 1, 2], 初始 best = [0, 1, 2]
// i=0(a=1): first[0]<=0 -> q=0, t=(0+2)%3=2, best[2]=min(2,0)=0
// i=2(a=2): first[0..2]<=2 -> q=0, t=(0+4)%3=1, best[1]=min(1,0)=0
// i=2 右端余数 s=p[3]=1 -> 长度 = 3 - best[1] = 3 -> 返回 3
// 【复杂度分析】
// 时间复杂度：O(n + k^2)，空间复杂度：O(n + k)，其中 n 为数组长度，k <= 3000。
// ============================================================================
// clang-format on

class Solution {
    public int longestSubarray(int[] nums, int k) {
        int n = nums.length;
        int[] p = new int[n + 1];
        for (int i = 0; i < n; ++i) {
            p[i + 1] = (p[i] + nums[i]) % k;
            if (p[i + 1] < 0) {
                p[i + 1] += k;
            }
        }

        // 预处理每个前缀和余数首次出现的位置 first
        int[] first = new int[k];
        Arrays.fill(first, -1);
        for (int i = 0; i <= n; ++i) {
            if (first[p[i]] == -1) {
                first[p[i]] = i;
            }
        }

        Integer[] order = new Integer[k];
        int m = 0;
        for (int q = 0; q < k; ++q) {
            if (first[q] != -1) {
                order[m++] = q;
            }
        }

        // 按首次出现下标升序排列出现过的余数列表 order
        Arrays.sort(order, 0, m, (a, b) -> Integer.compare(first[a], first[b]));

        int[] pos = new int[k];
        int[] best = new int[k];
        Arrays.fill(best, Integer.MAX_VALUE);
        for (int q = 0; q < k; ++q) {
            if (first[q] != -1) {
                best[q] = first[q];
            }
        }

        int ans = 0;
        for (int i = 0; i < n; ++i) {
            int a = nums[i] % k;
            if (a < 0) {
                a += k;
            }

            // 单调推进 pos[a]，将满足 first[q] <= i 的左端余数转移至 t = (q + 2a) % k
            while (pos[a] < m && first[order[pos[a]]] <= i) {
                int q = order[pos[a]++];
                int t = (q + 2 * a) % k;
                best[t] = Math.min(best[t], first[q]);
            }

            int s = p[i + 1];
            if (best[s] != Integer.MAX_VALUE) {
                // 以当前右端余数 s 查询最小左端点 best[s] 并更新最长长度
                ans = Math.max(ans, i + 1 - best[s]);
            }
        }
        return ans;
    }
}