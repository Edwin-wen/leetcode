// clang-format off
// ============================================================================
// 248. 中心对称数 III - 方法一：按长度递归构造并过滤区间
//
// 【题目描述】
// 给定两个字符串 low 和 high 表示两个整数 low 和 high ，其中 low <= high ，返回 范围 [low, high] 内的 「中心对称数」总数 。
//
// 中心对称数 是一个数字在旋转了 180 度之后看起来依旧相同的数字（或者上下颠倒地看）。
//
// 示例 1:
//
// 输入: low = "50", high = "100"
// 输出: 3
//
// 示例 2:
//
// 输入: low = "0", high = "0"
// 输出: 1
//
// 提示:
//
// - 1 <= low.length, high.length <= 15
//
// - low 和 high 只包含数字
//
// - low <= high
//
// - low and high 不包含任何前导零，除了零本身。
//
// 【算法思路】
// 直接遍历 [low, high] 逐一校验中心对称性会超时。利用 247 题的构造方法，枚举目标长度 n ∈ [len(low), len(high)]，递归生成所有长度为 n 的合法中心对称数。
// 对于每个生成的中心对称数字符串 s（不含前导零，除非本身为 「0」），将其转为长整数并与 [low, high] 比较，统计落入闭区间内的个数。
//
// 【图示推演】
// 以 low = 「50」, high = 「100」 为例，长度范围为 a=2 到 b=3：
//   n=2: dfs(2) 生成 [「11」, 「69」, 「88」, 「96」]
//        其中满足 50 <= v <= 100 的有 69, 88, 96（计 3 个）
//   n=3: dfs(3) 生成 「101」, 「808」, 「609」 ... 最小为 101 > 100（计 0 个）
//   累计总数：3
//
// 【复杂度分析】
// 时间复杂度：O(b * 5^(b/2)) 级别，其中 b 为 high 的长度，共生成并解析该数量级的候选串。
// 空间复杂度：O(b * 5^(b/2)) 级别，用于递归栈及存储各长度的中心对称数列表。
// ============================================================================
// clang-format on

using ll = long long;

class Solution {
public:
    const vector<pair<char, char>> pairs = {{'1', '1'}, {'8', '8'}, {'6', '9'}, {'9', '6'}};

    int strobogrammaticInRange(string low, string high) {
        int n;
        function<vector<string>(int)> dfs = [&](int u) {
            // 递归基：u=0 返回空串，u=1 返回单字符中心对称数
            if (u == 0) return vector<string>{""};
            if (u == 1) return vector<string>{"0", "1", "8"};
            vector<string> ans;
            // 在长度 u-2 的对称串两侧扩展对称数字对，内层允许加 0
            for (auto& v : dfs(u - 2)) {
                for (auto& [l, r] : pairs) ans.push_back(l + v + r);
                if (u != n) ans.push_back('0' + v + '0');
            }
            return ans;
        };

        int a = low.size(), b = high.size();
        int ans = 0;
        ll l = stoll(low), r = stoll(high);
        // 枚举 [len(low), len(high)] 内的所有合法长度 n
        for (n = a; n <= b; ++n) {
            for (auto& s : dfs(n)) {
                ll v = stoll(s);
                // 转为 64 位整数判断是否落在 [low, high] 闭区间内
                if (l <= v && v <= r) {
                    ++ans;
                }
            }
        }
        return ans;
    }
};