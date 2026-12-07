// ============================================================================
// 2999. 统计强大整数的数目 - 方法一：数位 DP（记忆化搜索）
// 【算法思路】
// 利用前缀和思想将区间 [start, finish] 的计数转化为 count(finish) - count(start - 1)，其中 count(x) 表示 [0, x] 内满足后缀为 s 且各位不超过 limit 的整数个数。
// 将上界转为字符串 t，定义 dfs(pos, lim) 表示当前填到第 pos 位、是否受上界紧约束 lim 时的合法方案数：高位枚举 0..min(上界位, limit)，剩余位数等于 |s| 时，若不受限则直接返回 1，受限时需判断 s <= t[pos:]。
// 【图示推演】
// 以 start = 1, finish = 6000, limit = 4, s = 「124」 为例：
//   1. count(start - 1 = 0)：len(「0」) < len(「124」)，直接返回 0
//   2. count(finish = 6000)：共 4 位，后 3 位固定匹配 「124」
//      pos=0（最高位）：受限上界 6 与 limit=4 取较小值 up = 4
//      枚举 i in {0, 1, 2, 3, 4}，均满足 i < 6，故后续 lim = false，直接返回 1
//      共 5 种方案（124, 1124, 2124, 3124, 4124），答案 = 5 - 0 = 5。
// 【复杂度分析】
// 时间复杂度 O(log(finish) * limit)，状态数不超过上界位数；空间复杂度 O(log(finish))。
// ============================================================================

public class Solution {
    private string s;
    private string t;
    private long?[] f;
    private int limit;

    public long NumberOfPowerfulInt(long start, long finish, int limit, string s) {
        this.s = s;
        this.limit = limit;
        t = (start - 1).ToString();
        f = new long?[20];
        long a = Dfs(0, true);
        t = finish.ToString();
        f = new long?[20];
        long b = Dfs(0, true);
        // 利用前缀相减得到区间 [start, finish] 内的强大整数数目
        return b - a;
    }

    private long Dfs(int pos, bool lim) {
        if (t.Length < s.Length) {
            return 0;
        }
        if (!lim && f[pos].HasValue) {
            return f[pos].Value;
        }
        // 剩余位数恰好等于后缀长度时，受限需比较字典序
        if (t.Length - pos == s.Length) {
            return lim ? (string.Compare(s, t.Substring(pos)) <= 0 ? 1 : 0) : 1;
        }
        int up = lim ? t[pos] - '0' : 9;
        // 当前位可选数字上限受上界字符与 limit 双重约束
        up = Math.Min(up, limit);
        long ans = 0;
        for (int i = 0; i <= up; ++i) {
            ans += Dfs(pos + 1, lim && i == (t[pos] - '0'));
        }
        if (!lim) {
            f[pos] = ans;
        }
        return ans;
    }
}