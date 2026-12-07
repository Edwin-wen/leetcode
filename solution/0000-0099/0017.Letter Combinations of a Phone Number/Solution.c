// clang-format off
// ============================================================================
// 17. 电话号码的字母组合 - 方法一：遍历
//
// 【题目描述】
// 给定一个仅包含数字 2-9 的字符串，返回所有它能表示的字母组合。答案可以按 任意顺序 返回。
//
// 给出数字到字母的映射如下（与电话按键相同）。注意 1 不对应任何字母。
//
// [图示见题面]
//
// 示例 1：
//
// 输入：digits = "23"
// 输出：["ad","ae","af","bd","be","bf","cd","ce","cf"]
//
// 示例 2：
//
// 输入：digits = "2"
// 输出：["a","b","c"]
//
// 提示：
//
// - 1 <= digits.length <= 4
//
// - digits[i] 是范围 ['2', '9'] 的一个数字。
//
// 【算法思路】
// 电话按键组合本质上是每一位数字对应字母集合的笛卡尔积；当输入为空串时直接返回空列表。
// 建立数字 '2'-'9' 到对应字母串的映射表，将答案列表初始化为包含一个空串 [「」]。
// 依次读取 digits 中的每一位数字，将当前答案列表中的每个前缀与该数字对应的所有字母两两拼接，生成新一轮前缀列表并替换原列表，遍历完毕即得全部组合。
//
// 【图示推演】
// 示例：digits = 「23」 ('2'->「abc」, '3'->「def」)
// 初始: ans = [「」]
// 读 '2': ans = [「a」, 「b」, 「c」]
// 读 '3': ans = [「ad」, 「ae」, 「af」, 「bd」, 「be」, 「bf」, 「cd」, 「ce」, 「cf」]
//
// 【复杂度分析】
// - 时间复杂度：O(n * 4^n)，共最多 4^n 种组合，每种组合构造耗时 O(n)，n 为输入数字长度。
// - 空间复杂度：O(n * 4^n)，每一轮迭代需要存储中间所有前缀字符串（若不计最终返回列表，辅助空间亦为同阶）。
// ============================================================================
// clang-format on

char* d[] = {"abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};

char** letterCombinations(char* digits, int* returnSize) {
    // 空串特判直接返回空结果
    if (!*digits) {
        *returnSize = 0;
        return NULL;
    }

    int size = 1;
    char** ans = (char**) malloc(sizeof(char*));
    // 初始前缀集合只包含一个空字符串
    ans[0] = strdup("");

    for (int x = 0; digits[x]; ++x) {
        char* s = d[digits[x] - '2'];
        int len = strlen(s);
        char** t = (char**) malloc(sizeof(char*) * size * len);
        int tSize = 0;

        // 将现有前缀与当前数字对应的每个字母做笛卡尔积拼接
        for (int i = 0; i < size; ++i) {
            for (int j = 0; j < len; ++j) {
                int oldLen = strlen(ans[i]);
                char* tmp = (char*) malloc(oldLen + 2);
                strcpy(tmp, ans[i]);
                tmp[oldLen] = s[j];
                tmp[oldLen + 1] = '\0';
                t[tSize++] = tmp;
            }
            free(ans[i]);
        }
        free(ans);
        ans = t;
        size = tSize;
    }

    *returnSize = size;
    return ans;
}
