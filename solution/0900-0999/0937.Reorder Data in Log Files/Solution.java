// clang-format off
// ============================================================================
// 937. 重新排列日志文件 - 方法一：自定义排序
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
    public String[] reorderLogFiles(String[] logs) {
        // Java 对象数组的 Arrays.sort 为稳定排序（TimSort），可保持数字日志原序
        Arrays.sort(logs, (log1, log2) -> {
            // 限制 split 最大分段数为 2，分离标识符与日志正文
            String[] split1 = log1.split(" ", 2);
            String[] split2 = log2.split(" ", 2);

            boolean isLetter1 = Character.isLetter(split1[1].charAt(0));
            boolean isLetter2 = Character.isLetter(split2[1].charAt(0));

            // 同为字母日志按正文与标识符字典序比较，不同类型令字母日志靠前
            if (isLetter1 && isLetter2) {
                int cmp = split1[1].compareTo(split2[1]);
                if (cmp != 0) {
                    return cmp;
                }
                return split1[0].compareTo(split2[0]);
            }

            return isLetter1 ? -1 : (isLetter2 ? 1 : 0);
        });

        return logs;
    }
}
