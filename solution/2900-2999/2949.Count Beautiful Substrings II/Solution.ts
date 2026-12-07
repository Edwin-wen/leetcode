// ============================================================================
// 2949. 统计美丽子字符串 II - 方法一：前缀和 + 哈希表 + 分解质因子
//
// 【算法思路】
// 将元音视作 +1、辅音视作 -1，子串元辅音相等等价于两处前缀和 sum 相等；此时子串长度 len = 2v。
// 乘积条件 v^2 % k == 0 等价于 len^2 % (4k) == 0，即 len 必须是最小正整数 l 的倍数（l 通过对 4k 分解质因子并将各质因子幂次减半向上取整得到）。
// 因此遍历字符串时，用哈希表统计二元组 (i % l, sum) 的出现次数，当前状态的历史频次即为以 i 结尾的美丽子串数量。
//
// 【图示推演】
// 以 s = 「baeyh」, k = 2 为例：4k = 8 = 2^3 -> 平方根向上取整 l = 2^2 = 4
//   初始空前缀 (位置 -1)：(-1 mod 4 = 3, sum = 5) 计 1 次（偏移 n=5 避免负数）
//   i=0(b,-1): sum=4, key=(0,4) 频次 0 -> 记入
//   i=1(a,+1): sum=5, key=(1,5) 频次 0 -> 记入
//   i=2(e,+1): sum=6, key=(2,6) 频次 0 -> 记入
//   i=3(y,-1): sum=5, key=(3,5) 匹配初始 (3,5) -> ans += 1（子串 「baey」）
//   i=4(h,-1): sum=4, key=(0,4) 匹配 i=0 (0,4) -> ans += 1（子串 「aeyh」）
//   最终返回 2
//
// 【复杂度分析】
// 时间复杂度：O(n + sqrt(k))，分解 4k 的质因子需 O(sqrt(k))，扫描字符串需 O(n)。
// 空间复杂度：O(n)，哈希表最多存储 n + 1 个不同的前缀状态。
// ============================================================================

function beautifulSubstrings(s: string, k: number): number {
    // 计算满足 len^2 % (4k) == 0 的最小正周期长度 l
    const l = pSqrt(k * 4);
    const n = s.length;
    let sum = n;
    let ans = 0;
    const counter = new Map();
    // 初始空前缀对应下标 -1，(-1 mod l) 等价于 l - 1，左移 17 位与 sum 压缩为单个整数键
    counter.set(((l - 1) << 17) | sum, 1);
    for (let i = 0; i < n; i++) {
        const char = s[i];
        // 利用位掩码 AEIOU_MASK 快速判断当前字符是否为元音
        const bit = (AEIOU_MASK >> (char.charCodeAt(0) - 'a'.charCodeAt(0))) & 1;
        sum += bit * 2 - 1; // 1 -> 1    0 -> -1
        // 将 (i % l, sum) 压缩为唯一键并累加历史匹配次数
        const key = ((i % l) << 17) | sum;
        ans += counter.get(key) || 0; // ans += cnt[(i%k,sum)]++
        counter.set(key, (counter.get(key) ?? 0) + 1);
    }
    return ans;
}
const AEIOU_MASK = 1065233;

function pSqrt(n: number) {
    let res = 1;
    for (let i = 2; i * i <= n; i++) {
        let i2 = i * i;
        // 分解质因子：每对平方因子 i^2 在结果 l 中贡献一个 i，剩余单个因子 i 也贡献一个 i
        while (n % i2 == 0) {
            res *= i;
            n /= i2;
        }
        if (n % i == 0) {
            res *= i;
            n /= i;
        }
    }
    if (n > 1) {
        res *= n;
    }
    return res;
}
