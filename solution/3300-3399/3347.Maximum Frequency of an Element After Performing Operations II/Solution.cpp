// clang-format off
// ============================================================================
// 3347. 执行操作后元素的最高频率 II - 方法一：离散化差分
// 【算法思路】
// 与 I 题意相同，但值域扩大到 10^9，无法开定长差分数组，需使用有序映射（或对键排序）进行离散差分。
// 每个元素 x 可覆盖区间 [x - k, x + k]：在差分表 d 中对 x - k 加 1、x + k + 1 减 1，并在 x 处保底插入 0，保证所有原数组元素均作为候选目标被检查。
// 按坐标升序累计差分前缀和 s，对每个关键点 x 计算 min(s, cnt[x] + numOperations) 并取最大值。
// 【图示推演】
// 示例：nums = [5, 11, 20, 20], k = 5, numOperations = 1
// 区间：[0,10], [6,16], [15,25], [15,25]
// 扫描到 x=20 时：覆盖数 s = 2，cnt[20] = 2 -> min(2, 2 + 1) = 2
// 扫描到 x=15 时：覆盖数 s = 3，cnt[15] = 0 -> min(3, 0 + 1) = 1 -> 最大频率 2
// 【复杂度分析】
// 时间复杂度：O(n log n)，离散差分点至多 3n 个，排序或平衡树操作 O(n log n)。
// 空间复杂度：O(n)，存储频次表 cnt 与差分表 d。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxFrequency(vector<int>& nums, int k, int numOperations) {
        unordered_map<int, int> cnt;
        map<int, int> d;

        for (int x : nums) {
            cnt[x]++;
            // 确保原数组值 x 出现在有序差分映射中
            d[x];
            // 差分标记可变换区间 [x - k, x + k] 的左端点
            d[x - k]++;
            d[x + k + 1]--;
        }

        int ans = 0, s = 0;
        for (const auto& [x, t] : d) {
            s += t;
            // 覆盖数 s 受限于原频次 cnt[x] 加上最大操作数
            ans = max(ans, min(s, cnt[x] + numOperations));
        }

        return ans;
    }
};
