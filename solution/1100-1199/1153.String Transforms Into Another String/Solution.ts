// ============================================================================
// 1153. 字符串转化 - 方法一：哈希表
// 【算法思路】
// 每次操作将某字符的全部出现替换为另一字符，因此 str1 到 str2 必须是单值映射（同一字符不能映射到两个不同目标字符）。
// 若 str1 == str2 直接返回 true；否则若 str2 用满了全部 26 个小写字母，则没有空闲字符作为临时中转桶，无法打破字符替换环，必然返回 false。
// 【图示推演】
// 例 1：str1 = 「aabcc」, str2 = 「ccdee」
//   映射关系：a->c, b->d, c->e（无冲突），且 str2 仅用 3 种字母 < 26
//   按逆拓扑序 c->e, b->d, a->c 即可完成转化 -> true。
// 例 2：str1 = 「ab...z」, str2 = 「bc...a」
//   str2 用满 26 个字母，无空闲字符打破环 -> false。
// 【复杂度分析】
// 时间复杂度：O(n)，线性扫描字符串校验映射；空间复杂度：O(C)，字符集大小 C = 26。
// ============================================================================

function canConvert(str1: string, str2: string): boolean {
    // 两串相等无需转化
    if (str1 === str2) {
        return true;
    }
    // str2 覆盖全部 26 个小写字母时无中转字符
    if (new Set(str2).size === 26) {
        return false;
    }
    const d: Map<string, string> = new Map();
    for (const [i, c] of str1.split('').entries()) {
        // 记录并校验每个源字符对应的目标字符是否唯一
        if (!d.has(c)) {
            d.set(c, str2[i]);
        } else if (d.get(c) !== str2[i]) {
            return false;
        }
    }
    return true;
}
