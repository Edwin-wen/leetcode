// clang-format off
// ============================================================================
// 1363. 形成三的最大倍数 - 方法一：贪心 + 动态规划 + 逆推
// 【算法思路】
// 先将 digits 升序排序，定义 f[i][j] 为前 i 个数字中选出若干个、其和模 3 余 j 的最大个数，转移方程为 f[i][j] = max(f[i-1][j], f[i-1][(j - x%3 + 3)%3] + 1)。
// 若 f[n][0] <= 0 返回空串；否则从 (n, 0) 逆向回溯，优先选大数字（因为已升序，从后往前能选则选），最后去除多余前导零。
// 【图示推演】
// digits = [8, 1, 9] -> 排序后 [1, 8, 9]
// DP 得 f[3][0] = 3 (总和 18 % 3 == 0)
// 逆推 i=3(9)->选, i=2(8)->选, i=1(1)->选 => 「981」
// 【复杂度分析】
// 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为数组长度。
// ============================================================================
// clang-format on

class Solution {
public:
    string largestMultipleOfThree(vector<int>& digits) {
        // 升序排序，便于逆推时优先选取较大数字放高位
        sort(digits.begin(), digits.end());
        int n = digits.size();
        int f[n + 1][3];
        memset(f, -0x3f, sizeof(f));
        f[0][0] = 0;
        for (int i = 1; i <= n; ++i) {
            for (int j = 0; j < 3; ++j) {
                // 状态转移：不选或选第 i 个数字，维护模 3 余 j 的最大长度
                f[i][j] = max(f[i - 1][j], f[i - 1][(j - digits[i - 1] % 3 + 3) % 3] + 1);
            }
        }
        if (f[n][0] <= 0) {
            return "";
        }
        string ans;
        for (int i = n, j = 0; i; --i) {
            int k = (j - digits[i - 1] % 3 + 3) % 3;
            // 逆向回溯重构所选数字，能转移则优先选取当前较大数字
            if (f[i - 1][k] + 1 == f[i][j]) {
                ans += digits[i - 1] + '0';
                j = k;
            }
        }
        int i = 0;
        while (i < ans.size() - 1 && ans[i] == '0') {
            ++i;
        }
        return ans.substr(i);
    }
};