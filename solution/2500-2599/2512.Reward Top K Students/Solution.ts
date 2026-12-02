// ============================================================================
// 2512. 奖励最顶尖的 K 名学生 - 方法一：哈希表 + 排序
// 【算法思路】
// 将正面词汇和负面词汇分别存入哈希集合 ps 和 ns，以实现 O(1) 的词汇查询。
// 遍历每位学生的评语，按空格分词后统计总分：正面词加 3 分，负面词减 1 分，将 (得分, 学生ID) 存入数组。
// 最后按「得分降序、得分相同时 ID 升序」的规则排序，取出前 k 名学生的 ID 即可。
// 【图示推演】
// 以 positive=[「smart」,「studious」], negative=[「not」], k=2 为例：
//   学生 1：「this student is not studious」 -> -1 + 3 = 2 分 -> (2, 1)
//   学生 2：「the student is smart」         -> +3     = 3 分 -> (3, 2)
//   按 (-score, id) 排序：[(3, 2), (2, 1)] -> 取前 2 名 ID：[2, 1]。
// 【复杂度分析】
// 时间复杂度：O(n log n + L)，L 为所有词表与评语的总字符数；空间复杂度：O(L + n)。
// ============================================================================

function topStudents(
    positive_feedback: string[],
    negative_feedback: string[],
    report: string[],
    student_id: number[],
    k: number,
): number[] {
    const n = student_id.length;
    const map = new Map<number, number>();
    // 将正面词与负面词转为集合，支持 O(1) 查询
    const ps = new Set(positive_feedback);
    const ns = new Set(negative_feedback);
    for (let i = 0; i < n; i++) {
        map.set(
            student_id[i],
            report[i].split(' ').reduce((r, s) => {
                // 正面词加 3 分，负面词减 1 分
                if (ps.has(s)) {
                    return r + 3;
                }
                if (ns.has(s)) {
                    return r - 1;
                }
                return r;
            }, 0),
        );
    }
    return [...map.entries()]
        // 按得分降序、得分相同时按 ID 升序排列
        .sort((a, b) => {
            if (a[1] === b[1]) {
                return a[0] - b[0];
            }
            return b[1] - a[1];
        })
        .map(v => v[0])
        .slice(0, k);
}
