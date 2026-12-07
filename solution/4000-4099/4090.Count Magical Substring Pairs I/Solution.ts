// ============================================================================
// 4090. 统计神奇子字符串对 I - 方法一：枚举分割点
// 【算法思路】
// 枚举分割点 j（0 <= j < n - 1），将三元组 (i, j, k) 拆分为以 j 结尾的左串 s[i..j] 和以 j + 1 开头的右串 s[j+1..k]。
// 先从 j 向左扩展统计每种不同字符数对应的左端点个数存入数组 cnt[1..26]，再从 j + 1 向右扩展，每一步将当前不同字符数对应的 cnt 值累加进答案。
// 【图示推演】
// 以 s = 「aba」 为例：
// j=0: 左侧 「a」-> cnt[1]=1; 右侧 「b」(1种) ans+=1, 「ba」(2种) ans+=0
// j=1: 左侧 「b」(1种), 「ab」(2种) -> cnt[1]=1, cnt[2]=1; 右侧 「a」(1种) ans+=1
// 总计 ans = 2
// 【复杂度分析】
// 时间复杂度：O(n^2)，枚举 O(n) 个分割点，每个分割点向左右各扫描一次。
// 空间复杂度：O(|Σ|)，字符集大小 |Σ| = 26。
// ============================================================================

function countMagicalPairs(s: string): number {
    const n = s.length;
    let ans = 0;
    // 枚举左右子串的分割点 j
    for (let j = 0; j < n - 1; j++) {
        const cnt1 = new Map<string, number>();
        const cnt = new Array(27).fill(0);
        for (let i = j; i >= 0; i--) {
            const c = s[i];
            cnt1.set(c, (cnt1.get(c) ?? 0) + 1);
            // 记录以 j 结尾的左串中各不同字符数的出现次数
            cnt[cnt1.size]++;
        }
        const cnt2 = new Map<string, number>();
        for (let k = j + 1; k < n; k++) {
            const c = s[k];
            cnt2.set(c, (cnt2.get(c) ?? 0) + 1);
            // 累加与当前右串不同字符数相等的左侧计数
            ans += cnt[cnt2.size];
        }
    }
    return ans;
}
