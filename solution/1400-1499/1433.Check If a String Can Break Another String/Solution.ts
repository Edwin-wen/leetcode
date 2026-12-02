// ============================================================================
// 1433. 检查一个字符串是否可以打破另一个字符串 - 方法一：排序 + 贪心比较
// 【算法思路】
// 若存在 s1 的某个排列能打破 s2 的某个排列，由贪心交换论证可知，将两字符串各自升序排序后逐位比较必然也能满足。
// 分别对 s1 和 s2 按字典序升序排序，检查是否对所有下标 i 都有 s1[i] >= s2[i]，或者对所有 i 都有 s2[i] >= s1[i]。
// 【图示推演】
// s1 = 「abc」, s2 = 「xya」
// 升序排序后：cs1 = ['a', 'b', 'c'], cs2 = ['a', 'x', 'y']
// 逐位比较 cs2 >= cs1：'a'>='a', 'x'>='b', 'y'>='c' -> 全部成立，返回 true
// 【复杂度分析】
// 时间复杂度 O(n log n)，空间复杂度 O(n) 或 O(log n)（取决于排序实现与语言特性）。
// ============================================================================

function checkIfCanBreak(s1: string, s2: string): boolean {
    const cs1: string[] = Array.from(s1);
    const cs2: string[] = Array.from(s2);
    // 将两字符串转为字符数组并升序排序
    cs1.sort();
    cs2.sort();
    const check = (cs1: string[], cs2: string[]) => {
        for (let i = 0; i < cs1.length; i++) {
            // 逐位判断是否存在 cs1[i] < cs2[i]
            if (cs1[i] < cs2[i]) {
                return false;
            }
        }
        return true;
    };
    // 只要任一方向全部满足不小于则返回 true
    return check(cs1, cs2) || check(cs2, cs1);
}
