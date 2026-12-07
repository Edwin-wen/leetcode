// ============================================================================
// 2949. 统计美丽子字符串 II - 方法一：前缀和 + 哈希表 + 分解质因子
//
// 【题目描述】
// 给你一个字符串 s 和一个正整数 k 。
//
// 用 vowels 和 consonants 分别表示字符串中元音字母和辅音字母的数量。
//
// 如果某个字符串满足以下条件，则称其为 美丽字符串 ：
//
// - vowels == consonants，即元音字母和辅音字母的数量相等。
//
// - (vowels * consonants) % k == 0，即元音字母和辅音字母的数量的乘积能被 k 整除。
//
// 返回字符串 s 中 非空美丽子字符串 的数量。
//
// 子字符串是字符串中的一个连续字符序列。
//
// 英语中的 元音字母 为 'a'、'e'、'i'、'o' 和 'u' 。
//
// 英语中的 辅音字母 为除了元音字母之外的所有字母。
//
// 示例 1：
//
// 输入：s = "baeyh", k = 2
// 输出：2
// 解释：字符串 s 中有 2 个美丽子字符串。
// - 子字符串 "baeyh"，vowels = 2（["a","e"]），consonants = 2（["y","h"]）。
// 可以看出字符串 "aeyh" 是美丽字符串，因为 vowels == consonants 且 vowels * consonants % k == 0 。
// - 子字符串 "baeyh"，vowels = 2（["a","e"]），consonants = 2（["b","y"]）。
// 可以看出字符串 "baey" 是美丽字符串，因为 vowels == consonants 且 vowels * consonants % k == 0 。
// 可以证明字符串 s 中只有 2 个美丽子字符串。
//
// 示例 2：
//
// 输入：s = "abba", k = 1
// 输出：3
// 解释：字符串 s 中有 3 个美丽子字符串。
// - 子字符串 "abba"，vowels = 1（["a"]），consonants = 1（["b"]）。
// - 子字符串 "abba"，vowels = 1（["a"]），consonants = 1（["b"]）。
// - 子字符串 "abba"，vowels = 2（["a","a"]），consonants = 2（["b","b"]）。
// 可以证明字符串 s 中只有 3 个美丽子字符串。
//
// 示例 3：
//
// 输入：s = "bcdf", k = 1
// 输出：0
// 解释：字符串 s 中没有美丽子字符串。
//
// 提示：
//
// - 1 <= s.length <= 5 * 10^4
//
// - 1 <= k <= 1000
//
// - s 仅由小写英文字母组成。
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
