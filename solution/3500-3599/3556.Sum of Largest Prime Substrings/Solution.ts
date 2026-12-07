// ============================================================================
// 3556. 最大质数子字符串之和 - 方法一：枚举 + 哈希表
// 【算法思路】
// 字符串长度 n <= 10，所有连续子串最多只有 n(n+1)/2 <= 55 个。两层循环枚举起点 i 和终点 j，边扫描边通过 x = x * 10 + (s[j] - '0') 递推构造对应整数（自动忽略前导零）。
// 对每个构造出的整数 x 使用 O(sqrt(x)) 试除法判断是否为质数，若是则加入哈希集合 st 去重。
// 最后将集合中的不同质数升序排序，累加最大的至多 3 个质数之和并返回。
// 【图示推演】
// 以 s = 「12234」 为例：
// 1. 枚举所有子串并判质数去重：st = {2, 3, 23, 223, 1223}
// 2. 升序排序：[2, 3, 23, 223, 1223]
// 3. 取最大的 3 个求和：1223 + 223 + 23 = 1469
// 【复杂度分析】
// 时间复杂度：O(n^2 * sqrt(M))，其中 n <= 10 为字符串长度，M <= 10^n 为最大子串数值。
// 空间复杂度：O(n^2)，哈希集合最多存储 O(n^2) 个不同质数。
// ============================================================================

function sumOfLargestPrimes(s: string): number {
    const st = new Set<number>();
    const n = s.length;

    for (let i = 0; i < n; i++) {
        let x = 0;
        for (let j = i; j < n; j++) {
            // 递推构造子串整数，质数存入 Set 去重
            x = x * 10 + Number(s[j]);
            if (isPrime(x)) {
                st.add(x);
            }
        }
    }

    const sorted = Array.from(st).sort((a, b) => a - b);
    // 升序排序后截取最大的至多 3 个质数求和
    const topThree = sorted.slice(-3);
    return topThree.reduce((sum, val) => sum + val, 0);
}

function isPrime(x: number): boolean {
    if (x < 2) return false;
    // 试除法判断质数
    for (let i = 2; i * i <= x; i++) {
        if (x % i === 0) return false;
    }
    return true;
}
