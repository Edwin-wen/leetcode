// clang-format off
// ============================================================================
// 937. 重新排列日志文件 - 方法一：自定义排序
//
// 【题目描述】
// 给你一个日志数组 logs。每条日志都是以空格分隔的字串，其第一个字为字母与数字混合的 标识符 。
//
// 有两种不同类型的日志：
//
// - 字母日志：除标识符之外，所有字均由小写字母组成
//
// - 数字日志：除标识符之外，所有字均由数字组成
//
// 请按下述规则将日志重新排序：
//
// - 所有 字母日志 都排在 数字日志 之前。
//
// - 字母日志 在内容不同时，忽略标识符后，按内容 字典顺序 排序；在内容相同时，按标识符排序。
//
// - 数字日志 应该保留原来的相对顺序。
//
// 返回日志的 最终 顺序。
//
// 示例 1：
//
// 输入：logs = ["dig1 8 1 5 1","let1 art can","dig2 3 6","let2 own kit dig","let3 art zero"]
// 输出：["let1 art can","let3 art zero","let2 own kit dig","dig1 8 1 5 1","dig2 3 6"]
// 解释：
// 字母日志的内容都不同，所以顺序为 "art can", "art zero", "own kit dig" 。
// 数字日志保留原来的相对顺序 "dig1 8 1 5 1", "dig2 3 6" 。
//
// 示例 2：
//
// 输入：logs = ["a1 9 2 3 1","g1 act car","zo4 4 7","ab1 off key dog","a8 act zoo"]
// 输出：["g1 act car","a8 act zoo","ab1 off key dog","a1 9 2 3 1","zo4 4 7"]
//
// 提示：
//
// - 1 <= logs.length <= 100
//
// - 3 <= logs[i].length <= 100
//
// - logs[i] 中，字与字之间都用 单个 空格分隔
//
// - 题目数据保证 logs[i] 都有一个标识符，并且在标识符之后至少存在一个字
//
// 【算法思路】
// 每条日志以第一个空格为界拆分为「标识符 id」与「正文内容 content」，通过 content 首字符是否为字母即可区分字母日志和数字日志。
// 使用稳定排序配合自定义比较规则：
// 1. 所有字母日志严格排在数字日志之前；
// 2. 两条均为字母日志时，先按 content 字典序升序，若 content 相同再按 id 字典序升序；
// 3. 两条均为数字日志时，比较器返回相等（保持原先后顺序），依赖稳定排序保留其初始相对位置。
//
// 【图示推演】
// 以 logs = [「dig1 8 1 5 1」, 「let1 art can」, 「dig2 3 6」, 「let2 own kit dig」, 「let3 art zero」] 为例：
//   拆分后提取类型与排序键：
//   - 「dig1 8 1 5 1」  ──> 数字日志（键=1, 原序第 0）
//   - 「let1 art can」    ──> 字母日志（键=(0, 「art can」, 「let1」)）
//   - 「dig2 3 6」        ──> 数字日志（键=1, 原序第 2）
//   - 「let2 own kit dig」──> 字母日志（键=(0, 「own kit dig」, 「let2」)）
//   - 「let3 art zero」   ──> 字母日志（键=(0, 「art zero」, 「let3」)）
//   稳定排序结果：[「let1 art can」, 「let3 art zero」, 「let2 own kit dig」, 「dig1 8 1 5 1」, 「dig2 3 6」]。
//
// 【复杂度分析】
// 时间复杂度：O(L * n log n)，其中 n 为日志条数，L 为单条日志平均长度，排序需 O(n log n) 次比较且每次字符串切分比对耗时 O(L)；空间复杂度：O(n * L) 或 O(n)（取决于各语言排序及字符串切片分配）。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<string> reorderLogFiles(vector<string>& logs) {
        // 使用 stable_sort 保证数字日志的原始相对顺序不变
        stable_sort(logs.begin(), logs.end(), [](const string& log1, const string& log2) {
            // 按首个空格拆分标识符与日志内容，判断首字符是否为字母
            int idx1 = log1.find(' ');
            int idx2 = log2.find(' ');
            string id1 = log1.substr(0, idx1);
            string id2 = log2.substr(0, idx2);
            string content1 = log1.substr(idx1 + 1);
            string content2 = log2.substr(idx2 + 1);

            bool isLetter1 = isalpha(content1[0]);
            bool isLetter2 = isalpha(content2[0]);

            // 同为字母日志时先比正文再比标识符；否则字母日志优先于数字日志
            if (isLetter1 && isLetter2) {
                if (content1 != content2) {
                    return content1 < content2;
                }
                return id1 < id2;
            }

            return isLetter1 > isLetter2;
        });

        return logs;
    }
};
