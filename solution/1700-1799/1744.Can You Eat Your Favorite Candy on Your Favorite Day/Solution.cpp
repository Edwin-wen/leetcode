// clang-format off
// ============================================================================
// 1744. 你能在你最喜欢的那天吃到你最喜欢的糖果吗？ - 方法一：前缀和 + 区间交集判断
//
// 【算法思路】
// 预处理前缀和数组 s，其中 s[t] 表示第 0..(t-1) 类糖果的总数，因此第 t 类糖果的编号区间（1-based）为 [s[t] + 1, s[t + 1]]。
// 从第 0 天到第 day 天共经过 day + 1 天：每天至少吃 1 颗、至多吃 mx 颗，因此第 day 天能吃到的糖果编号范围为 [day + 1, (day + 1) * mx]。
// 两个闭区间有交集的充要条件为：day + 1 <= s[t + 1]（即 day < s[t + 1]）且 (day + 1) * mx >= s[t] + 1（即 (day + 1) * mx > s[t]）。注意使用 64 位整数防止乘法溢出。
//
// 【图示推演】
// 例：candiesCount = [7, 4, 5, 3, 8] -> 前缀和 s = [0, 7, 11, 16, 19, 27]
//   查询 [t=0, day=2, mx=2]：least=2 < s[1]=7 且 most=(2+1)*2=6 > s[0]=0 -> true
//   查询 [t=4, day=2, mx=4]：most=(2+1)*4=12 <= s[4]=19 -> 吃不到第 4 类 -> false
//
// 【复杂度分析】
// - 时间复杂度：O(n + q)，其中 n 为糖果种类数，q 为查询次数，每次查询 O(1) 判定。
// - 空间复杂度：O(n)，用于存储长度为 n + 1 的前缀和数组 s。
// ============================================================================
// clang-format on

using ll = long long;

class Solution {
public:
    vector<bool> canEat(vector<int>& candiesCount, vector<vector<int>>& queries) {
        int n = candiesCount.size();
        vector<ll> s(n + 1);
        // 预处理糖果数量的前缀和数组 s
        for (int i = 0; i < n; ++i) s[i + 1] = s[i] + candiesCount[i];
        vector<bool> ans;
        for (auto& q : queries) {
            int t = q[0], day = q[1], mx = q[2];
            // 计算第 day 天前最少与最多能吃到的糖果边界（用 long long 防溢出）
            ll least = day, most = 1ll * (day + 1) * mx;
            // 判断可吃糖果区间与第 t 类糖果编号区间是否存在交集
            ans.emplace_back(least < s[t + 1] && most > s[t]);
        }
        return ans;
    }
};