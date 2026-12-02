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

impl Solution {
    pub fn people_aware_of_secret(n: i32, delay: i32, forget: i32) -> i32 {
        let n = n as usize;
        let delay = delay as usize;
        let forget = forget as usize;
        let m = (n << 1) + 10;
        let modulo: i64 = 1_000_000_007;

        let mut d = vec![0i64; m];
        let mut cnt = vec![0i64; m];

        cnt[1] = 1;
        for i in 1..=n {
            if cnt[i] > 0 {
                d[i] = (d[i] + cnt[i]) % modulo;
                // 在差分数组中登记第 i 天新增与第 i+forget 天遗忘
                d[i + forget] = (d[i + forget] - cnt[i] + modulo) % modulo;
                let mut nxt = i + delay;
                while nxt < i + forget {
                    // 向分享窗口 [i+delay, i+forget) 传播新增知情人数
                    cnt[nxt] = (cnt[nxt] + cnt[i]) % modulo;
                    nxt += 1;
                }
            }
        }

        let mut ans: i64 = 0;
        for i in 1..=n {
            // 对差分数组求和还原第 n 天知情人数
            ans = (ans + d[i]) % modulo;
        }
        ans as i32
    }
}
