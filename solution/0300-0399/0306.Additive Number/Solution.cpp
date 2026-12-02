// clang-format off
// ============================================================================
// 306. 累加数 - 方法一：枚举前两个加数 + DFS 验证后续串
//
// 【算法思路】
// 累加序列从第 3 项起每一项都等于前两项之和，因此只要确定了前两个数 a 和 b 的切分位置，整条序列的后续拆分方式就完全确定了。
// 用两重循环枚举第一个数的结束下标 i 与第二个数的结束下标 j：若某段长度大于 1 且以 '0' 开头，则因禁止前导零而跳过或提前终止（C++╱Go╱Java 同时限制每段不超过 18 位以防 64 位整数溢出）。
// 随后调用 dfs(a, b, rest) 递归检验剩余字符串 rest：若 rest 为空说明全部匹配成功；否则若 a + b > 0 且 rest 首字符为 '0' 则失败；枚举前缀长度检查是否等于 a + b，匹配则滚动递归 dfs(b, a + b, rest[i:])。
//
// 【图示推演】
// 示例：num = 「199100199」
// 枚举 i=1 (a=1), j=3 (b=99), rest=「100199」
//   dfs(1, 99, 「100199」): a+b=100 匹配前缀「100」
//     dfs(99, 100, 「199」): a+b=199 匹配前缀「199」
//       dfs(100, 199, 「」): 空串 -> 返回 true
//
// 【复杂度分析】
// - 时间复杂度：O(n^3)，枚举前两个数有 O(n^2) 种划分，每种划分的后续验证链长总计为 O(n)。
// - 空间复杂度：O(n)，递归栈深度与子串切片占用线性空间。
// ============================================================================
// clang-format on

class Solution {
public:
    bool isAdditiveNumber(string num) {
        int n = num.size();
        for (int i = 1; i < min(n - 1, 19); ++i) {
            for (int j = i + 1; j < min(n, i + 19); ++j) {
                // 第一个数若多于 1 位且首字符为 '0'，后续更长切片也不合法，直接 break
                if (i > 1 && num[0] == '0') break;
                // 第二个数禁止多位数前导零；切片长度限制在 18 位以内避免 long long 溢出
                if (j - i > 1 && num[i] == '0') continue;
                auto a = stoll(num.substr(0, i));
                auto b = stoll(num.substr(i, j - i));
                if (dfs(a, b, num.substr(j, n - j))) return true;
            }
        }
        return false;
    }

    bool dfs(long long a, long long b, string num) {
        if (num == "") return true;
        // 当目标和 a + b > 0 时，剩余串不能以 '0' 开头
        if (a + b > 0 && num[0] == '0') return false;
        for (int i = 1; i < min((int) num.size() + 1, 19); ++i)
            // 截取前缀判断是否等于 a + b，命中则滚动推进到 (b, a + b)
            if (a + b == stoll(num.substr(0, i)))
                if (dfs(b, a + b, num.substr(i, num.size() - i)))
                    return true;
        return false;
    }
};