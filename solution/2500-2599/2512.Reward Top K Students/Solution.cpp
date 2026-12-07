// clang-format off
// ============================================================================
// 2512. 奖励最顶尖的 K 名学生 - 方法一：哈希表 + 排序
// 【题目描述】
// 给你两个字符串数组 positive_feedback 和 negative_feedback ，分别包含表示正面的和负面的词汇。不会 有单词同时是正面的和负面的。
//
// 一开始，每位学生分数为 0 。每个正面的单词会给学生的分数 加 3 分，每个负面的词会给学生的分数 减 1 分。
//
// 给你 n 个学生的评语，用一个下标从 0 开始的字符串数组 report 和一个下标从 0 开始的整数数组 student_id 表示，其中 student_id[i] 表示这名学生的 ID ，这名学生的评语是 report[i] 。每名学生的 ID 互不相同。
//
// 给你一个整数 k ，请你返回按照得分 从高到低 最顶尖的 k 名学生。如果有多名学生分数相同，ID 越小排名越前。
//
// 示例 1：
//
// 输入：positive_feedback = ["smart","brilliant","studious"], negative_feedback = ["not"], report = ["this student is studious","the student is smart"], student_id = [1,2], k = 2
// 输出：[1,2]
// 解释：
// 两名学生都有 1 个正面词汇，都得到 3 分，学生 1 的 ID 更小所以排名更前。
//
// 示例 2：
//
// 输入：positive_feedback = ["smart","brilliant","studious"], negative_feedback = ["not"], report = ["this student is not studious","the student is smart"], student_id = [1,2], k = 2
// 输出：[2,1]
// 解释：
// - ID 为 1 的学生有 1 个正面词汇和 1 个负面词汇，所以得分为 3-1=2 分。
// - ID 为 2 的学生有 1 个正面词汇，得分为 3 分。
// 学生 2 分数更高，所以返回 [2,1] 。
//
// 提示：
//
// - 1 <= positive_feedback.length, negative_feedback.length <= 10^4
//
// - 1 <= positive_feedback[i].length, negative_feedback[j].length <= 100
//
// - positive_feedback[i] 和 negative_feedback[j] 都只包含小写英文字母。
//
// - positive_feedback 和 negative_feedback 中不会有相同单词。
//
// - n == report.length == student_id.length
//
// - 1 <= n <= 10^4
//
// - report[i] 只包含小写英文字母和空格 ' ' 。
//
// - report[i] 中连续单词之间有单个空格隔开。
//
// - 1 <= report[i].length <= 100
//
// - 1 <= student_id[i] <= 10^9
//
// - student_id[i] 的值 互不相同 。
//
// - 1 <= k <= n
//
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
public:
    vector<int> topStudents(vector<string>& positive_feedback, vector<string>& negative_feedback, vector<string>& report, vector<int>& student_id, int k) {
        // 将正面词与负面词存入哈希集合，支持 O(1) 查询
        unordered_set<string> ps(positive_feedback.begin(), positive_feedback.end());
        unordered_set<string> ns(negative_feedback.begin(), negative_feedback.end());
        vector<pair<int, int>> arr;
        int n = report.size();
        for (int i = 0; i < n; ++i) {
            int sid = student_id[i];
            vector<string> ws = split(report[i], ' ');
            int t = 0;
            for (auto& w : ws) {
                // 正面词加 3 分，负面词减 1 分
                if (ps.count(w)) {
                    t += 3;
                } else if (ns.count(w)) {
                    t -= 1;
                }
            }
            // 存入 (-得分, 学生ID)，利用默认升序实现得分降序、ID 升序
            arr.push_back({-t, sid});
        }
        // 排序后取前 k 名学生的 ID
        sort(arr.begin(), arr.end());
        vector<int> ans;
        for (int i = 0; i < k; ++i) {
            ans.emplace_back(arr[i].second);
        }
        return ans;
    }

    vector<string> split(string& s, char delim) {
        stringstream ss(s);
        string item;
        vector<string> res;
        while (getline(ss, item, delim)) {
            res.emplace_back(item);
        }
        return res;
    }
};