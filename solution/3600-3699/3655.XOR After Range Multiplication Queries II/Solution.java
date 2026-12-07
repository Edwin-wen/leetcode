// clang-format off
// ============================================================================
// 3655. 区间乘法查询后的异或 II - 方法一：根号分治 + 乘法差分
// 【题目描述】
// 给你一个长度为 n 的整数数组 nums 和一个大小为 q 的二维整数数组 queries，其中 queries[i] = [l_i, r_i, k_i, v_i]。
//
// 对于每个查询，需要按以下步骤依次执行操作：
//
// - 设定 idx = l_i。
//
// - 当 idx <= r_i 时：
//
// - 更新：nums[idx] = (nums[idx] * v_i) % (10^9 + 7)。
//
// - 将 idx += k_i。
//
// 在处理完所有查询后，返回数组 nums 中所有元素的 按位异或 结果。
//
// 示例 1：
//
// 输入： nums = [1,1,1], queries = [[0,2,1,4]]
//
// 输出： 4
//
// 解释：
//
// - 唯一的查询 [0, 2, 1, 4] 将下标 0 到下标 2 的每个元素乘以 4。
//
// - 数组从 [1, 1, 1] 变为 [4, 4, 4]。
//
// - 所有元素的异或为 4 ^ 4 ^ 4 = 4。
//
// 示例 2：
//
// 输入： nums = [2,3,1,5,4], queries = [[1,4,2,3],[0,2,1,2]]
//
// 输出： 31
//
// 解释：
//
// - 第一个查询 [1, 4, 2, 3] 将下标 1 和 3 的元素乘以 3，数组变为 [2, 9, 1, 15, 4]。
//
// - 第二个查询 [0, 2, 1, 2] 将下标 0、1 和 2 的元素乘以 2，数组变为 [4, 18, 2, 15, 4]。
//
// - 所有元素的异或为 4 ^ 18 ^ 2 ^ 15 ^ 4 = 31。
//
// 提示：
//
// - 1 <= n == nums.length <= 10^5
//
// - 1 <= nums[i] <= 10^9
//
// - 1 <= q == queries.length <= 10^5
//
// - queries[i] = [l_i, r_i, k_i, v_i]
//
// - 0 <= l_i <= r_i < n
//
// - 1 <= k_i <= n
//
// - 1 <= v_i <= 10^5
//
// 【算法思路】
// 设阈值 B = floor(sqrt(n)) + 1，对查询按步长 k 根号分治：当 k > B 时，单次查询最多涉及 n / B = O(sqrt(n)) 个元素，直接暴力模拟更新。
// 当 k <= B 时，同一 (k, res = l % k) 对应的下标构成等差数列，在离散位置 t1 = (l - res) / k 处记录乘 v 事件，在 t2 + 1 处记录乘 v 的模逆元（费马小定理快速幂）事件形成乘法差分；最后对每个 (k, res) 排序合并同位置事件，扫描等差数列将前缀乘积施加到 nums，最后求全数组异或和。
// 【图示推演】
// 根号分治（B = sqrt(n) + 1）：
//   k > B  -> 直接步长 k 暴力乘 v，单次 O(sqrt(n))
//   k <= B -> 按 (k, res=l%k) 写入乘法差分事件：(t1, *v) 与 (t2+1, *inv(v))
//   合并排序后扫等差数列 idx = res + t*k，维护前缀积 cur 更新 nums[idx]，最后求异或
// 【复杂度分析】
// 时间复杂度：O((n + q) * sqrt(n) + q log q)，其中 n 为数组长度、q 为查询数；空间复杂度：O(n + q)。
// ============================================================================
// clang-format on

class Solution {
    private static final int MOD = 1_000_000_007;

    public int xorAfterQueries(int[] nums, int[][] queries) {
        int n = nums.length;
        // 设定根号分治阈值 B = sqrt(n) + 1
        int B = (int) Math.sqrt(n) + 1;
        List<int[]>[][] events = new List[B + 1][];
        for (int k = 1; k <= B; ++k) {
            events[k] = new List[k];
            for (int res = 0; res < k; ++res) {
                events[k][res] = new ArrayList<>();
            }
        }
        for (int[] q : queries) {
            int l = q[0], r = q[1], k = q[2], v = q[3];
            if (k > B) {
                // 大步长 k > B 直接暴力模拟，单次至多操作 O(sqrt(n)) 个元素
                for (int idx = l; idx <= r; idx += k) {
                    nums[idx] = (int) ((long) nums[idx] * v % MOD);
                }
            } else {
                int res = l % k;
                int t1 = (l - res) / k;
                int t2 = (r - res) / k;
                events[k][res].add(new int[] {t1, v});
                if (t2 + 1 <= (n - 1 - res) / k) {
                    // 小步长在右端之后乘以 v 的模逆元，构成区间乘法差分
                    events[k][res].add(new int[] {t2 + 1, (int) qpow(v, MOD - 2)});
                }
            }
        }
        for (int k = 1; k <= B; ++k) {
            for (int res = 0; res < k; ++res) {
                List<int[]> ev = events[k][res];
                if (ev.isEmpty()) {
                    continue;
                }
                ev.sort(Comparator.comparingInt(a -> a[0]));
                List<int[]> comp = new ArrayList<>();
                for (int[] p : ev) {
                    if (!comp.isEmpty() && comp.get(comp.size() - 1)[0] == p[0]) {
                        int[] last = comp.get(comp.size() - 1);
                        last[1] = (int) ((long) last[1] * p[1] % MOD);
                    } else {
                        comp.add(new int[] {p[0], p[1]});
                    }
                }
                long cur = 1;
                int ptr = 0, t = 0;
                for (int idx = res; idx < n; idx += k, ++t) {
                    // 沿等差数列扫描并维护前缀乘积 cur，批量更新 nums[idx]
                    while (ptr < comp.size() && comp.get(ptr)[0] == t) {
                        cur = cur * comp.get(ptr)[1] % MOD;
                        ++ptr;
                    }
                    nums[idx] = (int) (nums[idx] * cur % MOD);
                }
            }
        }
        int xr = 0;
        for (int x : nums) {
            xr ^= x;
        }
        return xr;
    }

    private long qpow(long a, long n) {
        long ans = 1;
        for (; n > 0; n >>= 1) {
            if ((n & 1) == 1) {
                ans = ans * a % MOD;
            }
            a = a * a % MOD;
        }
        return ans;
    }
}
