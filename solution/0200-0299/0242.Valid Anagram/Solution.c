// clang-format off
// ============================================================================
// 242. 有效的字母异位词 - 方法三：排序比较
//
// 【题目描述】
// 给定两个字符串 s 和 t ，编写一个函数来判断 t 是否是 s 的 字母异位词。
//
// 示例 1:
//
// 输入: s = "anagram", t = "nagaram"
// 输出: true
//
// 示例 2:
//
// 输入: s = "rat", t = "car"
// 输出: false
//
// 提示:
//
// - 1 <= s.length, t.length <= 5 * 10^4
//
// - s 和 t 仅包含小写字母
//
// 进阶: 如果输入字符串包含 unicode 字符怎么办？你能否调整你的解法来应对这种情况？
//
// 【算法思路】
// 字母异位词包含完全相同的字符多重集合，将两个字符串按字符字典序原地排序后必然完全一致。
// 先比较字符串长度，若相等则调用 qsort 对两串分别排序，再用 strcmp 检查排序后的字符串是否相等。
//
// 【图示推演】
// 以 s = 「anagram」, t = 「nagaram」 为例：
//   长度检查：strlen(s)=7 == strlen(t)=7
//   qsort(s) -> 「aaagmnr」
//   qsort(t) -> 「aaagmnr」
//   strcmp(s, t) == 0 => 返回 true
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序两个长度为 n 的字符串。
// 空间复杂度：O(log n)，qsort 递归栈开销。
// ============================================================================
// clang-format on

int cmp(const void* a, const void* b) {
    return *(char*) a - *(char*) b;
}

bool isAnagram(char* s, char* t) {
    int n = strlen(s);
    int m = strlen(t);
    // 长度不同则不可能互为字母异位词，直接返回 false
    if (n != m) {
        return 0;
    }
    // 对两个字符串分别按字符升序排序
    qsort(s, n, sizeof(char), cmp);
    qsort(t, n, sizeof(char), cmp);
    // 排序后逐字符相等即互为异位词
    return !strcmp(s, t);
}