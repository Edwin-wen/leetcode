// ============================================================================
// 3889. 镜像频次距离 - 方法一：哈希表
// 【算法思路】
// 先用哈希表 freq 统计字符串 s 中每个字符的出现次数；随后遍历 freq 中的每个字符 c，分别按字母表（a-z）或数字表（0-9）对称公式求出其镜像字符 m。
// 为避免无序镜像对 (c, m) 与 (m, c) 被重复统计，使用哈希集合 vis 记录已处理过的字符，若 m 已在 vis 中则跳过，否则将 c 加入 vis 并累加 |freq[c] - freq[m]|。
// 【图示推演】
// 以 s = 「ab1z9」为例（freq = {a:1, b:1, 1:1, z:1, 9:1}）：
//   c='a' -> 镜像 m='z'，未访问：vis={'a'}，ans += |1-1| = 0
//   c='b' -> 镜像 m='y'，未访问：vis={'a','b'}，ans += |1-0| = 1
//   c='1' -> m='8' -> ans+=1；c='z' -> m='a' 已在 vis 中跳过；c='9' -> m='0' -> ans+=1，总和 3
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为字符串长度；空间复杂度：O(|Σ|)，|Σ| <= 36。
// ============================================================================

function mirrorFrequency(s: string): number {
    const freq = new Map<string, number>();
    // 统计字符串中每个字符的出现频次
    for (const c of s) {
        freq.set(c, (freq.get(c) || 0) + 1);
    }

    let ans = 0;
    const vis = new Set<string>();

    for (const [c, v] of freq.entries()) {
        let m: string;

        if (/[a-z]/.test(c)) {
            // 按字母表或数字表对称位置计算镜像字符 m
            m = String.fromCharCode('a'.charCodeAt(0) + 25 - (c.charCodeAt(0) - 'a'.charCodeAt(0)));
        } else {
            m = String(9 - Number(c));
        }

        // 若镜像字符已处理过则跳过，避免重复统计同一镜像对
        if (vis.has(m)) {
            continue;
        }
        vis.add(c);

        const mv = freq.get(m) || 0;
        // 累加当前镜像对的频次绝对差
        ans += Math.abs(v - mv);
    }

    return ans;
}
