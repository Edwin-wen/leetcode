// clang-format off
// ============================================================================
// 2896. 执行操作使两个字符串相等 - 方法二：动态规划
//
// 【算法思路】
// 从左到右逐位扫描字符串，维护四个有限状态变量：done（已全部匹配）、one（欠一次远程配对）、last（当前位未匹配且准备向右邻接传递）、two（同时欠一次远程配对与一次邻接传递）。
// 当 s1[i] == s2[i] 时，可将 last 转为 one 或继续将 last、two 向右传递（代价各加 1）。
// 当 s1[i] != s2[i] 时，根据当前已遇差异数的奇偶性（done < n 表示偶数个）在四种状态间 O(1) 转移，最终返回 done。
//
// 【图示推演】
// 状态流转示意（done: 已配平, one: 欠一次操作1, last: 邻接传递中）：
// 遇差异（偶数 -> 奇数）：可从 done 支付 x 进入 one，或开启邻接传递进入 last
// 遇相同位：last/two 邻接传递步数 +1，或将 last 转为 one
// 遇差异（奇数 -> 偶数）：可用 one+x 或 last+1 配平回到 done
//
// 【复杂度分析】
// - 时间复杂度：O(n)，单次线性扫描字符串。
// - 空间复杂度：O(1)，仅使用常数个状态变量。
// ============================================================================
// clang-format on

class Solution {
    public int minOperations(String s1, String s2, int x) {
        int n = s1.length();
        int inf = 50_000;
        int one = inf, two = inf, last = inf;
        int done = 0;
        for (int i = 0; i < n; i++) {
            // 当前位相同：邻接传递状态 last 与 two 继续向右延伸（代价 +1）
            if (s1.charAt(i) == s2.charAt(i)) {
                one = Math.min(one, last);
                last = last + 1;
                two = two + 1;
                continue;
            }
            // 遇到第奇数个差异：由偶数态 done/two 转移到奇数态 one/last
            if (done < n) {
                one = Math.min(two + 1, done + x);
                last = Math.min(two + x, done);
                done = two = inf;
                continue;
            }
            // 遇到第偶数个差异：用操作一 (one+x) 或邻接传递 (last+1) 完成配平
            done = Math.min(one + x, last + 1);
            two = one;
            one = last = inf;
            continue;
        }
        return done == inf ? -1 : done;
    }
}