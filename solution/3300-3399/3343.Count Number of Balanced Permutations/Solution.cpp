// clang-format off
// ============================================================================
// 3343. 统计平衡排列的数目 - 方法一：记忆化搜索 + 组合数学
// 【算法思路】
// 统计 0~9 每个数字的出现次数 cnt[i] 与数字总和 s；若 s 为奇数则不可能平衡，直接返回 0。
// 按数字种类 i = 0..9 依次决定分配给奇数位和偶数位的个数，用组合数消除相同数字的重复排列：设 dfs(i, j, a, b) 表示从数字 i 开始填、奇数位还需和 j、奇数位还剩 a 个空位、偶数位还剩 b 个空位时的平衡排列数。
// 枚举数字 i 分给奇数位的个数 l，则分给偶数位 r = cnt[i] - l；在 0 <= r <= b 且 l*i <= j 时，将 C(a, l) * C(b, r) * dfs(i+1, j-l*i, a-l, b-r) 累加到答案中。
// 【图示推演】
// 示例：num = 「123」 -> n = 3, s = 6 (目标和 s/2 = 3), 奇数位 a=1, 偶数位 b=2
// 数字 1,2,3 各 1 个：要使奇数位 1 个数字之和为 3，只能把数字 3 分给奇数位(l=1, r=0)
// 数字 1(l=0,r=1)：C(1,0)*C(2,1)=2；数字 2(l=0,r=1)：C(1,0)*C(1,1)=1；数字 3(l=1,r=0)：C(1,1)*C(0,0)=1
// 总方案数：2 * 1 * 1 = 2（即 「132」 和 「231」）
// 【复杂度分析】
// 时间复杂度：O(|Sigma| * n^2 * (n + |Sigma|))，其中 |Sigma| = 10 为数字种类数。
// 空间复杂度：O(|Sigma|^2 * n^2)，四维记忆化表与组合数预处理表的空间开销。
// ============================================================================
// clang-format on

using ll = long long;
const int MX = 80;
const int MOD = 1e9 + 7;
ll c[MX][MX];

auto init = [] {
    c[0][0] = 1;
    for (int i = 1; i < MX; ++i) {
        c[i][0] = 1;
        for (int j = 1; j <= i; ++j) {
            // 杨辉三角预处理组合数 C(i, j) mod MOD
            c[i][j] = (c[i - 1][j] + c[i - 1][j - 1]) % MOD;
        }
    }
    return 0;
}();

class Solution {
public:
    int countBalancedPermutations(string num) {
        int cnt[10]{};
        int s = 0;
        for (char& c : num) {
            ++cnt[c - '0'];
            s += c - '0';
        }
        // 数字总和为奇数时无法平分到奇偶位，直接返回 0
        if (s % 2) {
            return 0;
        }
        int n = num.size();
        int m = n / 2 + 1;
        int f[10][s / 2 + 1][m][m + 1];
        memset(f, -1, sizeof(f));
        auto dfs = [&](this auto&& dfs, int i, int j, int a, int b) -> int {
            if (i > 9) {
                // 所有数字 0~9 分配完毕，仅当剩余和与剩余空位均为 0 时合法
                return ((j | a | b) == 0 ? 1 : 0);
            }
            if (a == 0 && j) {
                return 0;
            }
            if (f[i][j][a][b] != -1) {
                return f[i][j][a][b];
            }
            int ans = 0;
            for (int l = 0; l <= min(cnt[i], a); ++l) {
                int r = cnt[i] - l;
                if (r >= 0 && r <= b && l * i <= j) {
                    // 从剩余 a 个奇数位选 l 个、b 个偶数位选 r 个放置数字 i 并递归
                    int t = c[a][l] * c[b][r] % MOD * dfs(i + 1, j - l * i, a - l, b - r) % MOD;
                    ans = (ans + t) % MOD;
                }
            }
            return f[i][j][a][b] = ans;
        };
        // 奇数位共 n/2 个、偶数位共 (n+1)/2 个，目标奇数位和为 s/2
        return dfs(0, s / 2, n / 2, (n + 1) / 2);
    }
};
