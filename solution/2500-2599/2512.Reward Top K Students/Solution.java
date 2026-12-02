// clang-format off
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
// clang-format on

class Solution {
    public List<Integer> topStudents(String[] positive_feedback, String[] negative_feedback,
        String[] report, int[] student_id, int k) {
        // 用哈希集合分别存储正面词与负面词
        Set<String> ps = new HashSet<>();
        Set<String> ns = new HashSet<>();
        for (var s : positive_feedback) {
            ps.add(s);
        }
        for (var s : negative_feedback) {
            ns.add(s);
        }
        int n = report.length;
        int[][] arr = new int[n][0];
        for (int i = 0; i < n; ++i) {
            int sid = student_id[i];
            int t = 0;
            for (var s : report[i].split(" ")) {
                // 正面词加 3 分，负面词减 1 分
                if (ps.contains(s)) {
                    t += 3;
                } else if (ns.contains(s)) {
                    t -= 1;
                }
            }
            arr[i] = new int[] {t, sid};
        }
        // 按得分降序、得分相同时按 ID 升序排列
        Arrays.sort(arr, (a, b) -> a[0] == b[0] ? a[1] - b[1] : b[0] - a[0]);
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < k; ++i) {
            ans.add(arr[i][1]);
        }
        return ans;
    }
}