// clang-format off
// ============================================================================
// 3728. 边界与内部和相等的稳定子数组 - 方法一：前缀和 + 哈希表 + 枚举
//
// 【题目描述】
// 给你一个整数数组 capacity。
//
// 当满足以下条件时，子数组 capacity[l..r] 被视为 稳定 数组：
//
// - 其长度 至少 为 3。
//
// - 首 元素与 尾 元素都等于它们之间所有元素的 和（即 capacity[l] = capacity[r] = capacity[l + 1] + capacity[l + 2] + ... + capacity[r - 1]）。
//
// 返回一个整数，表示 稳定子数组 的数量。
//
// 子数组 是数组中的连续且非空的元素序列。
//
// 示例 1：
//
// 输入： capacity = [9,3,3,3,9]
//
// 输出： 2
//
// 解释：
//
// - [9,3,3,3,9] 是稳定数组，因为首尾元素都是 9，且它们之间元素之和为 3 + 3 + 3 = 9。
//
// - [3,3,3] 是稳定数组，因为首尾元素都是 3，且它们之间元素之和为 3。
//
// 示例 2：
//
// 输入： capacity = [1,2,3,4,5]
//
// 输出： 0
//
// 解释：
//
// 不存在长度至少为 3 且首尾元素相等的子数组，因此答案为 0。
//
// 示例 3：
//
// 输入： capacity = [-4,4,0,0,-8,-4]
//
// 输出： 1
//
// 解释：
//
// [-4,4,0,0,-8,-4] 是稳定数组，因为首尾元素都是 -4，且它们之间元素之和为 4 + 0 + 0 + (-8) = -4。
//
// 提示：
//
// - 3 <= capacity.length <= 10^5
//
// - -10^9 <= capacity[i] <= 10^9
//
// 【算法思路】
// 设前缀和 s[i] = sum(capacity[0..i-1])。子数组 [l..r]（r - l >= 2）稳定的充要条件为：
// capacity[l] == capacity[r] 且 s[r] - s[l + 1] == capacity[l]，即 capacity[l] + s[l + 1] == s[r]。
// 枚举右端点 r（从 2 到 n-1），先将刚满足长度 >= 3 的左端点 l = r - 2 对应的二元组
// (capacity[l], capacity[l] + s[l + 1]) 记入哈希表，再查询 (capacity[r], s[r]) 的出现次数累加到答案。
//
// 【图示推演】
// 以 capacity = [9, 3, 3, 3, 9] 为例，前缀和 s = [0, 9, 12, 15, 18, 27]：
// r = 2, l = 0: 插入 (9, 9+9=18)，查询 (3, 12) -> 0
// r = 3, l = 1: 插入 (3, 3+12=15)，查询 (3, 15) -> 1（子数组 [3,3,3]）
// r = 4, l = 2: 插入 (3, 3+15=18)，查询 (9, 18) -> 1（子数组 [9,3,3,3,9]）
// 总计返回 2。
//
// 【复杂度分析】
// 时间复杂度：O(n)，预处理前缀和与单次枚举右端点均为线性时间。
// 空间复杂度：O(n)，用于存储前缀和数组与哈希表。
// ============================================================================
// clang-format on

struct PairHash {
    size_t operator()(const pair<int, long long>& p) const {
        // 自定义 pair 哈希函数，支持 unordered_map 以二元组为键
        return hash<int>()(p.first) ^ (hash<long long>()(p.second) << 1);
    }
};

class Solution {
public:
    long long countStableSubarrays(vector<int>& capacity) {
        int n = capacity.size();
        vector<long long> s(n + 1, 0);
        for (int i = 1; i <= n; ++i) {
            // 预处理前缀和数组 s，s[i] 为前 i 个元素之和
            s[i] = s[i - 1] + capacity[i - 1];
        }

        unordered_map<pair<int, long long>, int, PairHash> cnt;
        long long ans = 0;

        for (int r = 2; r < n; ++r) {
            int l = r - 2;
            // 将合法左端点 l = r - 2 的特征键 (val, val + s[l+1]) 加入哈希表
            pair<int, long long> keyL = {capacity[l], capacity[l] + s[l + 1]};
            cnt[keyL] += 1;

            pair<int, long long> keyR = {capacity[r], s[r]};
            // 查询满足条件的左端点数量并累加到答案
            ans += cnt.count(keyR) ? cnt[keyR] : 0;
        }

        return ans;
    }
};
