// ============================================================================
// 2327. 知道秘密的人数 - 方法一：差分数组 + 模拟
// 【算法思路】
// 用 cnt[i] 记录第 i 天新得知秘密的人数（初始 cnt[1] = 1），用差分数组 d 记录每天仍记得秘密的人数净变化量。
// 第 i 天新知情的 cnt[i] 个人在第 i 天加入知情群体（d[i] += cnt[i]），并在第 i + forget 天遗忘离开（d[i + forget] -= cnt[i]）。
// 同时他们在区间 [i + delay, i + forget) 的每一天都会向 cnt[i] 个新人分享秘密，故累加到对应的 cnt[nxt]；最终第 n 天知情总人数为 d[1..n] 的前缀和。
// 【图示推演】
// n = 6, delay = 2, forget = 4
// i=1: cnt[1]=1 -> d[1]+=1, d[5]-=1; 分享给第 3,4 天: cnt[3]+=1, cnt[4]+=1
// i=3: cnt[3]=1 -> d[3]+=1, d[7]-=1; 分享给第 5,6 天: cnt[5]+=1, cnt[6]+=1
// i=4: cnt[4]=1 -> d[4]+=1, d[8]-=1; 分享给第 6 天: cnt[6]+=1
// 前缀和 sum(d[1..6]) = 1 + 0 + 1 + 1 + (1-1) + 2 = 5
// 【复杂度分析】
// 时间复杂度：O(n * (forget - delay)) <= O(n^2)，每天向后更新至多 forget - delay 天。
// 空间复杂度：O(n)，差分数组 d 与计数数组 cnt 长度均为 O(n)。
// ============================================================================

function peopleAwareOfSecret(n: number, delay: number, forget: number): number {
    const mod = 1e9 + 7;
    const m = (n << 1) + 10;
    const d: number[] = Array(m).fill(0);
    const cnt: number[] = Array(m).fill(0);

    cnt[1] = 1;
    for (let i = 1; i <= n; ++i) {
        if (cnt[i] > 0) {
            d[i] = (d[i] + cnt[i]) % mod;
            // 差分记录第 i 天知情与第 i+forget 天遗忘的净变化
            d[i + forget] = (d[i + forget] - cnt[i] + mod) % mod;
            let nxt = i + delay;
            while (nxt < i + forget) {
                // 在分享期内每天向 cnt[nxt] 累加新知情人数
                cnt[nxt] = (cnt[nxt] + cnt[i]) % mod;
                ++nxt;
            }
        }
    }

    let ans = 0;
    for (let i = 1; i <= n; ++i) {
        // 累加差分数组前 n 项得到第 n 天知情总人数
        ans = (ans + d[i]) % mod;
    }
    return ans;
}
