// clang-format off
// ============================================================================
// 3076. 数组中的最短非公共子字符串 - 方法一：枚举
//
// 【算法思路】
// 1. 数据规模较小（n <= 100，字符串长度 m <= 20），可直接对每个字符串 arr[i] 枚举所有子串。
// 2. 为满足「最短且字典序最小」，按子串长度 j 从 1 到 m 递增枚举；一旦在某个长度找到合法子串，即可在当前长度内取字典序最小者后结束更长长度的枚举。
// 3. 对每个候选子串 sub，仅当它优于当前 ans[i] 时，再检查它是否出现在其他任意 arr[k] (k != i) 中，若均未出现则更新 ans[i]。
//
// 【图示推演】
// 以 arr = [「cab」, 「ad」, 「bad」, 「c」] 为例，求 arr[0] = 「cab」：
// 长度 j = 1：「c」在 arr[3]，「a」在 arr[1]，「b」在 arr[2] -> 均不合法
// 长度 j = 2：「ca」未出现在其他串 -> ans[0] = 「ca」；「ab」也未出现且 「ab」 < 「ca」 -> ans[0] = 「ab」
// 该长度已找到答案，停止枚举，arr[0] 的结果为 「ab」。
//
// 【复杂度分析】
// 时间复杂度：O(n^2 * m^4)，其中 n 为数组长度，m 为字符串最大长度（m <= 20）。
// 空间复杂度：O(m)，用于存储临时枚举的子串。
// ============================================================================
// clang-format on

class Solution {
    public String[] shortestSubstrings(String[] arr) {
        int n = arr.length;
        String[] ans = new String[n];
        Arrays.fill(ans, "");
        for (int i = 0; i < n; ++i) {
            int m = arr[i].length();
            // 按子串长度 j 递增枚举，找到最短合法子串后不再枚举更长长度
            for (int j = 1; j <= m && ans[i].isEmpty(); ++j) {
                for (int l = 0; l <= m - j; ++l) {
                    String sub = arr[i].substring(l, l + j);
                    // 剪枝：仅在 sub 字典序更小时检查其余字符串
                    if (ans[i].isEmpty() || sub.compareTo(ans[i]) < 0) {
                        boolean ok = true;
                        for (int k = 0; k < n && ok; ++k) {
                            // 判断其他字符串是否包含当前子串 sub
                            if (k != i && arr[k].contains(sub)) {
                                ok = false;
                            }
                        }
                        if (ok) {
                            ans[i] = sub;
                        }
                    }
                }
            }
        }
        return ans;
    }
}