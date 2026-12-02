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