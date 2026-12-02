// clang-format off
// ============================================================================
// 1815. 得到新鲜甜甜圈的最多组数 - 方法一：贪心 + 状态压缩 + 记忆化搜索
//
// 【算法思路】
// 人数为 batchSize 倍数的组不影响后续余数，可贪心优先安排并直接计入初始答案。
// 其余组按人数模 batchSize 的余数分类（范围 1 ~ batchSize-1，最多 8 种余数），每种余数最多 30 组，
// 可用 5 个二进制位记录一种余数的剩余组数，将所有余数计数压缩进单个 64 位整数 state。
// 记忆化搜索 dfs(state, mod) 返回当前剩余状态 state、前缀余数 mod 时还能让多少组开心：
// 枚举剩余数量非零的余数 i 安排在当前位置，若 mod == 0 则当前组开心加 1，递归求解并取最大。
//
// 【图示推演】
// 示例: batchSize = 3, groups = [1, 2, 3, 4, 5, 6]
//   余 0 的组: [3, 6] -> 初始 ans = 2
//   非零余数: 1(2组), 2(2组) -> 压缩进 state
//   dfs 安排顺序 2, 1 (和为3, +1), 2, 1 (和为3, +1) -> 额外开心 2 组
// 总计 2 + 2 = 4。
//
// 【复杂度分析】
// 时间复杂度：O(batchSize * prod(cnt_i + 1))，状态数为各余数计数的乘积。
// 空间复杂度：O(prod(cnt_i + 1))，记忆化哈希表存储已访问状态。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxHappyGroups(int batchSize, vector<int>& groups) {
        using ll = long long;
        unordered_map<ll, int> f;
        ll state = 0;
        int ans = 0;
        for (auto& v : groups) {
            int i = v % batchSize;
            ans += i == 0;
            if (i) {
                // 每种余数占 5 个二进制位，累加对应余数的剩余组数
                state += 1ll << (i * 5);
            }
        }
        function<int(ll, int)> dfs = [&](ll state, int mod) {
            if (f.count(state)) {
                return f[state];
            }
            int res = 0;
            int x = mod == 0;
            for (int i = 1; i < batchSize; ++i) {
                // 检查余数 i 是否还有剩余组，有则尝试安排
                if (state >> (i * 5) & 31) {
                    int t = dfs(state - (1ll << (i * 5)), (mod + i) % batchSize);
                    // 当前前缀余数为 0 时，本组能吃到新鲜甜甜圈，得分加 1
                    res = max(res, t + x);
                }
            }
            return f[state] = res;
        };
        ans += dfs(state, 0);
        return ans;
    }
};