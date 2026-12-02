// clang-format off
// ============================================================================
// 1477. 找两个和为目标值且不重叠的子数组 - 方法一：哈希表 + 前缀和 + 动态规划
//
// 【算法思路】
// 1. 数组元素均为正整数，前缀和严格递增，因此每个前缀和值只对应唯一位置，可用哈希表 d 记录「前缀和 -> 1-based 下标」，初始 d[0] = 0。
// 2. 定义 f[i] 表示前 i 个元素中，和为 target 的最短子数组长度，初始 f[0] = inf。
// 3. 从左到右遍历 i = 1..n，先继承 f[i] = f[i-1]，累加前缀和 s。若 s - target 存在于 d 中，记 j = d[s - target]，则区间 [j+1, i] 和为 target，长度为 i - j。
// 4. 此时用 f[j] + (i - j) 更新全局最小长度和 ans（左段必在 1..j 内，保证与 [j+1, i] 不重叠），并用 i - j 更新 f[i]。最后将 d[s] = i 存入哈希表。
//
// 【图示推演】
// 示例：arr = [3, 2, 2, 4, 3], target = 3
//   i=1, v=3, s=3 : s-3=0 在 d 中(j=0), 段 [1,1] 长 1 -> f[1]=1, ans=min(inf, inf+1)=inf
//   i=2, v=2, s=5 : 无匹配 -> f[2]=1
//   i=3, v=2, s=7 : 无匹配 -> f[3]=1
//   i=4, v=4, s=11: 无匹配 -> f[4]=1
//   i=5, v=3, s=14: s-3=11 在 d 中(j=4), 段 [5,5] 长 1 -> ans=min(inf, f[4]+1)=2
//   返回 ans = 2
//
// 【复杂度分析】
// - 时间复杂度：O(n)，单次遍历数组且哈希表查询插入均为 O(1)。
// - 空间复杂度：O(n)，用于存储前缀和哈希表 d 与 DP 数组 f。
// ============================================================================
// clang-format on

class Solution {
public:
    int minSumOfLengths(vector<int>& arr, int target) {
        unordered_map<int, int> d;
        d[0] = 0;
        int s = 0, n = arr.size();
        int f[n + 1];
        const int inf = 1 << 30;
        f[0] = inf;
        int ans = inf;
        for (int i = 1; i <= n; ++i) {
            int v = arr[i - 1];
            s += v;
            // 默认继承前 i-1 个元素中的最短合法子数组长度
            f[i] = f[i - 1];
            // 若存在前缀和 s - target，则区间 [j+1, i] 和为 target
            if (d.count(s - target)) {
                int j = d[s - target];
                // 更新前 i 个元素的最短合法子数组长度
                f[i] = min(f[i], i - j);
                // 将左侧不重叠最优长度 f[j] 与当前段长相加更新答案
                ans = min(ans, f[j] + i - j);
            }
            d[s] = i;
        }
        return ans > n ? -1 : ans;
    }
};