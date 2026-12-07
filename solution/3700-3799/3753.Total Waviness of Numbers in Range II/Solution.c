// clang-format off
// ============================================================================
// 3753. 范围内总波动值 II - 方法一：数位 DP
//
// 【算法思路】
// 数据范围增至 10^15，将区间和转化为前缀相减：calc(num2) - calc(num1 - 1)。
// 用数位 DP 从高位到低位填数，dfs(pos, prev2, prev1, started, limit) 同时返回两个值：
// (后续能构成的有效数字个数 cnt, 这些数字在后续产生的总波动值 wav)。
// 当已至少填过两位（prev2 != 10）且 prev1 严格大于或小于 prev2 与当前位 d 时，prev1 形成峰或谷（add = 1），
// 该峰/谷会对后续全部 tc 个合法数字各贡献 1 点波动值，故总波动值累加 tw + tc * add。
//
// 【图示推演】
// 以 calc(121) 为例，当高位已填 「12」(prev2=1, prev1=2) 来到个位 pos=2：
// d = 0: 2 > 1 且 2 > 0 (峰, add=1)，后续 tc=1, tw=0 -> 贡献 wav += 0 + 1*1 = 1
// d = 1: 2 > 1 且 2 > 1 (峰, add=1)，后续 tc=1, tw=0 -> 贡献 wav += 0 + 1*1 = 1
// 其余前缀同理累加，最终 calc(num2) - calc(num1 - 1) 即为区间总波动值。
//
// 【复杂度分析】
// 时间复杂度：O(L * 11 * 11 * 2 * 10)，其中 L = log10(num2) <= 16 为十进制位数。
// 空间复杂度：O(L * 11 * 11 * 2)，用于存储记忆化计数表与波动值表。
// ============================================================================
// clang-format on

static int len, digits[20];
static long long fCnt[20][11][11][2];
static long long fWav[20][11][11][2];
static char vis[20][11][11][2];
static long long cnt, wav;

static void dfs(int pos, int prev2, int prev1, int started, int limit) {
    if (pos == len) {
        cnt = started;
        wav = 0;
        return;
    }
    // 非贴上界状态命中缓存时直接复用 cnt 和 wav
    if (!limit && vis[pos][prev2][prev1][started]) {
        cnt = fCnt[pos][prev2][prev1][started];
        wav = fWav[pos][prev2][prev1][started];
        return;
    }
    int up = limit ? digits[pos] : 9;
    long long c = 0, w = 0;
    for (int d = 0; d <= up; ++d) {
        int nlimit = limit && d == up;
        int ns, np2, np1, add = 0;
        if (started == 0) {
            if (d == 0) {
                ns = 0;
                np2 = 10;
                np1 = 10;
            } else {
                ns = 1;
                np2 = 10;
                np1 = d;
            }
        } else {
            ns = 1;
            np2 = prev1;
            np1 = d;
            // 已填至少两位时，判断 prev1 相对 prev2 与当前位 d 是否构成峰或谷
            if (prev2 != 10 && ((prev1 > prev2 && prev1 > d) || (prev1 < prev2 && prev1 < d))) {
                add = 1;
            }
        }
        dfs(pos + 1, np2, np1, ns, nlimit);
        c += cnt;
        // 当前位产生的峰/谷对后续所有 cnt 个数字各贡献 1 点波动值
        w += wav + add * cnt;
    }
    if (!limit) {
        vis[pos][prev2][prev1][started] = 1;
        fCnt[pos][prev2][prev1][started] = c;
        fWav[pos][prev2][prev1][started] = w;
    }
    cnt = c;
    wav = w;
}

static long long calc(long long x) {
    if (x < 0) {
        return 0;
    }
    len = 0;
    if (x == 0) {
        digits[len++] = 0;
    } else {
        int buf[20];
        int l = 0;
        while (x) {
            buf[l++] = x % 10;
            x /= 10;
        }
        for (int i = l - 1; i >= 0; --i) {
            digits[len++] = buf[i];
        }
    }
    memset(vis, 0, sizeof(vis));
    dfs(0, 10, 10, 0, 1);
    return wav;
}

long long totalWaviness(long long num1, long long num2) {
    // 通过前缀差分计算闭区间 [num1, num2] 的总波动值
    return calc(num2) - calc(num1 - 1);
}
