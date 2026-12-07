// clang-format off
// ============================================================================
// 420. 强密码检验器 - 方法一：分长度讨论 + 贪心替换与删除
//
// 【题目描述】
// 满足以下条件的密码被认为是强密码：
//
// - 由至少 6 个，至多 20 个字符组成。
//
// - 包含至少 一个小写 字母，至少 一个大写 字母，和至少 一个数字 。
//
// - 不包含连续三个重复字符 (比如 "Baaabb0" 是弱密码, 但是 "Baaba0" 是强密码)。
//
// 给你一个字符串 password ，返回 将 password 修改到满足强密码条件需要的最少修改步数。如果 password 已经是强密码，则返回 0 。
//
// 在一步修改操作中，你可以：
//
// - 插入一个字符到 password ，
//
// - 从 password 中删除一个字符，或
//
// - 用另一个字符来替换 password 中的某个字符。
//
// 示例 1：
//
// 输入：password = "a"
// 输出：5
//
// 示例 2：
//
// 输入：password = "aA1"
// 输出：3
//
// 示例 3：
//
// 输入：password = "1337C0d3"
// 输出：0
//
// 提示：
//
// - 1 <= password.length <= 50
//
// - password 由字母、数字、点 '.' 或者感叹号 '!' 组成
//
// 【算法思路】
// 强密码需同时满足：长度 ∈ [6, 20]、包含大小写字母和数字（3 类字符）、无连续 3 个相同字符。设缺失字符种类数为 3 - types。
// 按原串长度 n 分三类讨论：
// 1. n < 6：需要插入至少 6 - n 次（插入同时能补齐种类并打断至多 1 处连续重复），答案为 max(6 - n, 3 - types)。
// 2. 6 <= n <= 20：无需增删长度，仅需用替换拆散每个长度为 cnt 的连续相同段（每段需 cnt / 3 次替换），答案为 max(replace, 3 - types)。
// 3. n > 20：必须先删除 remove = n - 20 个字符，删除应贪心用来尽量抵消后续替换次数：优先在 cnt % 3 == 0 的段删 1 字符（省 1 次替换），其次在 cnt % 3 == 1 的段删 2 字符（省 1 次替换），最后每 3 次删除抵消 1 次替换，总步数为 (n - 20) + max(replace, 3 - types)。
//
// 【图示推演】
// 连续段长度 cnt >= 3 时，删减性价比优先级（抵消 1 次替换所需的删除数）：
//   cnt % 3 == 0（如 aaa）   : 删 1 个 -> 长度 2 -> 省 1 次替换（性价比最高）
//   cnt % 3 == 1（如 aaaa）  : 删 2 个 -> 长度 2 -> 省 1 次替换（次高，计入 remove2）
//   cnt % 3 == 2（如 aaaaa） : 删 3 个 -> 长度 2 -> 省 1 次替换（兜底，use3 = min(replace, remove / 3)）
//
// 【复杂度分析】
// 时间复杂度：O(n)，线性扫描密码统计字符种类与各连续段长度。
// 空间复杂度：O(1)（或 Java 中 O(n) 字符数组开销），仅使用常数统计变量。
// ============================================================================
// clang-format on

class Solution {
    public int strongPasswordChecker(String password) {
        int types = countTypes(password);
        int n = password.length();
        if (n < 6) {
            // n < 6 时，所需步数为补充长度与补充字符种类的较大值
            return Math.max(6 - n, 3 - types);
        }
        char[] chars = password.toCharArray();
        if (n <= 20) {
            int replace = 0;
            int cnt = 0;
            char prev = '~';
            for (char curr : chars) {
                if (curr == prev) {
                    ++cnt;
                } else {
                    // 6 <= n <= 20 时，统计打断所有三连重复所需的最小替换次数
                    replace += cnt / 3;
                    cnt = 1;
                    prev = curr;
                }
            }
            replace += cnt / 3;
            return Math.max(replace, 3 - types);
        }
        int replace = 0, remove = n - 20;
        int remove2 = 0;
        int cnt = 0;
        char prev = '~';
        for (char curr : chars) {
            if (curr == prev) {
                ++cnt;
            } else {
                if (remove > 0 && cnt >= 3) {
                    // n > 20 时，优先将删减额度分配给 cnt % 3 == 0 的连续段
                    if (cnt % 3 == 0) {
                        --remove;
                        --replace;
                    } else if (cnt % 3 == 1) {
                        ++remove2;
                    }
                }
                replace += cnt / 3;
                cnt = 1;
                prev = curr;
            }
        }
        if (remove > 0 && cnt >= 3) {
            if (cnt % 3 == 0) {
                --remove;
                --replace;
            } else if (cnt % 3 == 1) {
                ++remove2;
            }
        }
        replace += cnt / 3;

        // 依次结算 2 删抵 1 替（use2）与 3 删抵 1 替（use3）后的净替换数
        int use2 = Math.min(Math.min(replace, remove2), remove / 2);
        replace -= use2;
        remove -= use2 * 2;

        int use3 = Math.min(replace, remove / 3);
        replace -= use3;
        remove -= use3 * 3;
        return (n - 20) + Math.max(replace, 3 - types);
    }

    private int countTypes(String s) {
        int a = 0, b = 0, c = 0;
        for (char ch : s.toCharArray()) {
            if (Character.isLowerCase(ch)) {
                a = 1;
            } else if (Character.isUpperCase(ch)) {
                b = 1;
            } else if (Character.isDigit(ch)) {
                c = 1;
            }
        }
        return a + b + c;
    }
}