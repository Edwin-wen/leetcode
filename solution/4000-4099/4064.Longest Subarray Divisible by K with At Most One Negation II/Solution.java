// clang-format off
// ============================================================================
// 4064. 至多一次取反能被 K 整除的最长子数组 II - 方法一：前缀和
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