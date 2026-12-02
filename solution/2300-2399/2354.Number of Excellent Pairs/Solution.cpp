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
public:
    long long countExcellentPairs(vector<int>& nums, int k) {
        // 对 nums 去重，保证每个不同数对只被统计一次
        unordered_set<int> s(nums.begin(), nums.end());
        vector<int> cnt(32);
        // 统计每种二进制 1 个数对应的不同元素数量
        for (int v : s) ++cnt[__builtin_popcount(v)];
        long long ans = 0;
        for (int v : s) {
            int t = __builtin_popcount(v);
            for (int i = 0; i < 32; ++i) {
                // 利用 popcount(a&b)+popcount(a|b)=popcount(a)+popcount(b) 累加合法配对
                if (t + i >= k) {
                    ans += cnt[i];
                }
            }
        }
        return ans;
    }
};