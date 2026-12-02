// clang-format off
// ============================================================================
// 2354. 优质数对的数目 - 方法一：位运算性质 + 计数
//
// 【算法思路】
// 由容斥原理可知，对任意整数 a、b，popcount(a & b) + popcount(a | b) 恒等于 popcount(a) + popcount(b)。
// 由于题目要求统计不同数对，先对 nums 去重得到集合 s，统计去重后各二进制 1 个数（0~31）对应的元素数量 cnt[i]；再枚举每个元素 v 及其位数 t，累加所有满足 t + i >= k 的 cnt[i] 即可。
//
// 【图示推演】
// 示例：nums = [1, 2, 3, 1], k = 3
// 1. 去重：s = {1(01), 2(10), 3(11)}
// 2. 按 popcount 计数：cnt[1] = 2 (1, 2)，cnt[2] = 1 (3)
// 3. 枚举 v in s：v=1(t=1) 配 i>=2 得 cnt[2]=1；v=2(t=1) 得 1；v=3(t=2) 配 i>=1 得 cnt[1]+cnt[2]=3
// 4. 总计：1 + 1 + 3 = 5
//
// 【复杂度分析】
// 时间复杂度：O(n + U)，去重 O(n)，枚举位数表 U <= 32，整体 O(n)。
// 空间复杂度：O(n)，用于哈希集合去重。
// ============================================================================
// clang-format on

class Solution {
    public long countExcellentPairs(int[] nums, int k) {
        Set<Integer> s = new HashSet<>();
        for (int v : nums) {
            // 去重以统计不同的优质数对
            s.add(v);
        }
        long ans = 0;
        int[] cnt = new int[32];
        for (int v : s) {
            int t = Integer.bitCount(v);
            // 统计各二进制 1 位数对应的元素数量
            ++cnt[t];
        }
        for (int v : s) {
            int t = Integer.bitCount(v);
            for (int i = 0; i < 32; ++i) {
                // 若两数 popcount 之和 >= k，累加对应桶中的元素个数
                if (t + i >= k) {
                    ans += cnt[i];
                }
            }
        }
        return ans;
    }
}