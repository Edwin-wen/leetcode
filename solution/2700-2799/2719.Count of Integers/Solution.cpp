// clang-format off
// ============================================================================
// 2719. 统计整数数目 - 方法一：数位 DP
//
// 【算法思路】
// 区间 [num1, num2] 内满足数位和在 [min_sum, max_sum] 的整数个数，可转化为前缀差分：count(num2) - count(num1 - 1)。
// 设计数位 DP 函数 dfs(pos, s, limit)：从高位向低位填数字，记录当前位置 pos、已累计的数位和 s、是否受上界约束 limit。在不受限 (!limit) 时记忆化状态 f[pos][s]，末位返回 s 是否落入 [min_sum, max_sum]。
//
// 【图示推演】
// 以 num1 = 「1」, num2 = 「12」, min_sum = 1, max_sum = 8 为例：
//   dfs(num=「12」): 填 0x(01..08共8个) + 填 1x(10,11,12共3个) -> a = 11
//   num1 - 1 = 「0」: dfs(num=「0」) -> 仅 0(数位和0不在[1,8]) -> b = 0
//   最终答案: (a - b + mod) % mod = 11
//
// 【复杂度分析】
// 时间复杂度：O(10 * n * max_sum)，其中 n 为数字字符串长度。
// 空间复杂度：O(n * max_sum)，记忆化搜索状态表空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int count(string num1, string num2, int min_sum, int max_sum) {
        const int mod = 1e9 + 7;
        int f[23][220];
        memset(f, -1, sizeof(f));
        string num = num2;

        function<int(int, int, bool)> dfs = [&](int pos, int s, bool limit) -> int {
            if (pos >= num.size()) {
                // 递归到末位时判断数位和是否落在合法区间
                return s >= min_sum && s <= max_sum ? 1 : 0;
            }
            if (!limit && f[pos][s] != -1) {
                return f[pos][s];
            }
            // 受上界限制时当前位最大只能填 num[pos]，否则可填到 9
            int up = limit ? num[pos] - '0' : 9;
            int ans = 0;
            for (int i = 0; i <= up; ++i) {
                ans += dfs(pos + 1, s + i, limit && i == up);
                ans %= mod;
            }
            if (!limit) {
                f[pos][s] = ans;
            }
            return ans;
        };

        int a = dfs(0, 0, true);
        // 通过字符串借位计算 num1 - 1，实现前缀差分
        for (int i = num1.size() - 1; ~i; --i) {
            if (num1[i] == '0') {
                num1[i] = '9';
            } else {
                num1[i] -= 1;
                break;
            }
        }
        num = num1;
        memset(f, -1, sizeof(f));
        int b = dfs(0, 0, true);
        return (a - b + mod) % mod;
    }
};