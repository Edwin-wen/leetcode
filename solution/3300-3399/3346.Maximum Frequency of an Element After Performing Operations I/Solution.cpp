// clang-format off
// ============================================================================
// 3346. 执行操作后元素的最高频率 I - 方法一：有序差分数组
// 【算法思路】
// 每个元素 x 经过一次操作可变成区间 [x - k, x + k] 内的任意整数；若目标值 y 被 s 个这样的区间覆盖，其中原本就等于 y 的有 cnt[y] 个（无需消耗操作次数），其余 s - cnt[y] 个最多只能修改 numOperations 个。
// 因此以 y 为目标时能达到的最大频率为 min(s, cnt[y] + numOperations)。
// 使用有序映射 d 做差分：对每个 x 在 d[x - k] 加 1、d[x + k + 1] 减 1，并在 d[x] 处插入 0 确保原数组元素被枚举到；按键升序累加前缀和 s 并更新最大频率。
// 【图示推演】
// 示例：nums = [1, 4, 5], k = 1, numOperations = 2
// 区间：[0,2], [3,5], [4,6]；差分关键点：0(+1), 1(0), 3(+1-1=0), 4(+1), 5(0), 6(-1), 7(-1)
// 扫描到 x=4 时：覆盖数 s = 2，cnt[4] = 1 -> 频率 = min(2, 1 + 2) = 2
// 扫描所有关键点，最大频率为 2
// 【复杂度分析】
// 时间复杂度：O(n log n)，有序映射插入或排序耗时 O(n log n)。
// 空间复杂度：O(n)，哈希表 cnt 与差分映射 d 各存 O(n) 个键值。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxFrequency(vector<int>& nums, int k, int numOperations) {
        unordered_map<int, int> cnt;
        map<int, int> d;

        for (int x : nums) {
            cnt[x]++;
            // 确保原数组值 x 出现在差分关键点中
            d[x];
            // 差分标记可变换区间 [x - k, x + k] 的左端点
            d[x - k]++;
            d[x + k + 1]--;
        }

        int ans = 0, s = 0;
        for (const auto& [x, t] : d) {
            s += t;
            // 当前位置覆盖数 s 受限于原有频次 cnt[x] 加上最大操作数
            ans = max(ans, min(s, cnt[x] + numOperations));
        }

        return ans;
    }
};
