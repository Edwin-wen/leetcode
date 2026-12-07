// clang-format off
// ============================================================================
// 2698. 求一个整数的惩罚数 - 方法一：枚举 + DFS 剪枝
//
// 【算法思路】
// 枚举 1 到 n 的每个整数 i，将 x = i * i 转为十进制字符串 s，用递归函数 check(s, idx, target) 判断能否将 s[idx..] 分割为若干连续子串，使其数值之和恰好等于 target（初始 target = i）。
// 在 check 中从 idx 开始向右逐位累加当前段数值 y：若 y > target 则后续继续累加只会更大，直接剪枝 break；否则递归检验剩余后缀 check(s, j + 1, target - y)。
//
// 【图示推演】
// 以 i = 36, x = 1296, s = 「1296」 为例，check(「1296」, 0, 36)：
// 1. 切出 「1」(y=1 <= 36) -> 递归 check(「1296」, 1, 35)
// 2. 切出 「29」(y=29 <= 35) -> 递归 check(「1296」, 3, 6)
// 3. 切出 「6」(y=6 <= 6) -> 递归 check(「1296」, 4, 0) 到达末尾且剩余和为 0 -> 返回 true
// 因此 36 合法，累加 1296 到惩罚数中
//
// 【复杂度分析】
// - 时间复杂度：O(n * 2^d)，其中 d <= 7 为 i^2 的十进制位数，剪枝后实际运行极快。
// - 空间复杂度：O(d)，递归调用栈深度不超过平方数的十进制位数。
// ============================================================================
// clang-format on

class Solution {
public:
    int punishmentNumber(int n) {
        int ans = 0;
        for (int i = 1; i <= n; ++i) {
            int x = i * i;
            string s = to_string(x);
            // 检验 i*i 的十进制串能否分割求和得到 i，合法则累加平方
            if (check(s, 0, i)) {
                ans += x;
            }
        }
        return ans;
    }

    bool check(const string& s, int i, int x) {
        int m = s.size();
        // 扫描至字符串末尾时，剩余目标和恰好为 0 说明分割成功
        if (i >= m) {
            return x == 0;
        }
        int y = 0;
        for (int j = i; j < m; ++j) {
            y = y * 10 + s[j] - '0';
            // 当前段数值已超过剩余目标和，剪枝提前结束循环
            if (y > x) {
                break;
            }
            if (check(s, j + 1, x - y)) {
                return true;
            }
        }
        return false;
    }
};