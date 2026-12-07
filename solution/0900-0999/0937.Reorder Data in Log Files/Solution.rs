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
//
// 【语言实现说明】
// Rust 标准库 slice::sort_by 是稳定排序，数字日志间返回 Ordering::Equal 即可保留原顺序。
// ============================================================================

use std::cmp::Ordering;

impl Solution {
    pub fn reorder_log_files(logs: Vec<String>) -> Vec<String> {
        let mut logs = logs;

        // 使用稳定的 sort_by，按首个空格将每条日志切分为标识符和正文
        logs.sort_by(|log1, log2| {
            let split1: Vec<&str> = log1.splitn(2, ' ').collect();
            let split2: Vec<&str> = log2.splitn(2, ' ').collect();

            let is_letter1 = split1[1].chars().next().unwrap().is_alphabetic();
            let is_letter2 = split2[1].chars().next().unwrap().is_alphabetic();

            // 同为字母日志时依次比较正文内容与标识符
            if is_letter1 && is_letter2 {
                let cmp = split1[1].cmp(split2[1]);
                if cmp != Ordering::Equal {
                    return cmp;
                }
                return split1[0].cmp(split2[0]);
            }

            // 字母日志排在数字日志之前，两条数字日志视为相等以保留原序
            if is_letter1 {
                Ordering::Less
            } else if is_letter2 {
                Ordering::Greater
            } else {
                Ordering::Equal
            }
        });

        logs
    }
}
