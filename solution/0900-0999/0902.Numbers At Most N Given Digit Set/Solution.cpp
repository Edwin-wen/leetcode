// clang-format off
// ============================================================================
// 902. 最大为 N 的数字组合 - 方法一：数位 DP
// 【题目描述】
// 给定一个按 非递减顺序 排列的数字数组 digits 。你可以用任意次数 digits[i] 来写的数字。例如，如果 digits = ['1','3','5']，我们可以写数字，如 '13', '551', 和 '1351315'。
//
// 返回 可以生成的小于或等于给定整数 n 的正整数的个数 。
//
// 示例 1：
//
// 输入：digits = ["1","3","5","7"], n = 100
// 输出：20
// 解释：
// 可写出的 20 个数字是：
// 1, 3, 5, 7, 11, 13, 15, 17, 31, 33, 35, 37, 51, 53, 55, 57, 71, 73, 75, 77.
//
// 示例 2：
//
// 输入：digits = ["1","4","9"], n = 1000000000
// 输出：29523
// 解释：
// 我们可以写 3 个一位数字，9 个两位数字，27 个三位数字，
// 81 个四位数字，243 个五位数字，729 个六位数字，
// 2187 个七位数字，6561 个八位数字和 19683 个九位数字。
// 总共，可以使用D中的数字写出 29523 个整数。
//
// 示例 3:
//
// 输入：digits = ["7"], n = 8
// 输出：1
//
// 提示：
//
// - 1 <= digits.length <= 9
//
// - digits[i].length == 1
//
// - digits[i] 是从 '1' 到 '9' 的数
//
// - digits 中的所有值都 不同
//
// - digits 按 非递减顺序 排列
//
// - 1 <= n <= 10^9
//
// 【算法思路】
// 1. 将上界 n 转为长度为 m 的字符串 s，并用哈希集合 nums 存储允许使用的数字，以便 O(1) 判断。
// 2. 设计记忆化搜索 dfs(i, lead, limit)：处理到第 i 位，lead 表示前 i 位是否全为前导零，limit 表示是否受 s[i] 上界约束。
// 3. 枚举当前位数字 j ∈ [0, up]：若 j=0 且仍处于前导零状态，则继续保持 lead=true；否则仅当 j ∈ nums 时才可填入并置 lead=false。
// 4. 仅对不受上界限制且非前导零的状态 (!lead && !limit) 进行记忆化缓存 f[i]，避免重复计算。
// 【图示推演】
// 以 digits = [「1」,「3」], n = 25 (s = 「25」) 为例：
//   dfs(0, lead=T, limit=T), up=2：
//     ├─ j=0 (前导零) -> dfs(1, T, F): 可填 1, 3 -> 2 个一位数 (1, 3)
//     └─ j=1 (∈nums)  -> dfs(1, F, F): 可填 1, 3 -> 2 个两位数 (11, 13)
//   总计 2 + 2 = 4 个有效正整数。
// 【复杂度分析】
// 时间复杂度：O(m * D)，其中 m = log10(n) 为 n 的位数，D = 10 为十进制基数。
// 空间复杂度：O(m)，记忆化数组与递归栈空间均为 O(m)。
// ============================================================================
// clang-format on

class Solution {
public:
    int atMostNGivenDigitSet(vector<string>& digits, int n) {
        string s = to_string(n);
        unordered_set<int> nums;
        for (auto& x : digits) {
            nums.insert(stoi(x));
        }
        int m = s.size();
        int f[m];
        memset(f, -1, sizeof(f));
        auto dfs = [&](this auto&& dfs, int i, bool lead, bool limit) -> int {
            // 处理完所有数位，非前导零才构成合法正整数
            if (i >= m) {
                return lead ? 0 : 1;
            }
            // 非前导零且不受上界限制时，直接复用记忆化结果
            if (!lead && !limit && f[i] != -1) {
                return f[i];
            }
            // 受上界限制时最多填到 s[i]，否则可填到 9
            int up = limit ? s[i] - '0' : 9;
            int ans = 0;
            for (int j = 0; j <= up; ++j) {
                // 前导零可继续填 0，表示构造位数更短的数
                if (j == 0 && lead) {
                    ans += dfs(i + 1, true, limit && j == up);
                // 填入 digits 中允许的数字，并解除前导零状态
                } else if (nums.count(j)) {
                    ans += dfs(i + 1, false, limit && j == up);
                }
            }
            if (!lead && !limit) {
                f[i] = ans;
            }
            return ans;
        };
        return dfs(0, true, true);
    }
};
