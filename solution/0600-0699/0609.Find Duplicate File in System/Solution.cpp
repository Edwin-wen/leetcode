// clang-format off
// ============================================================================
// 609. 在系统中查找重复文件 - 方法一：哈希表
//
// 【算法思路】
// 题目中每个目录字符串以空格分隔目录路径和若干「文件名(内容)」条目。利用哈希表以文件内容为键、完整文件路径列表为值进行聚合。
// 遍历结束后，哈希表中对应列表长度大于 1 的桶即表示内容完全相同的重复文件组。
//
// 【图示推演】
// paths = [「root/a 1.txt(abcd) 2.txt(efgh)」, 「root/c 3.txt(abcd)」]
//   解析并写入哈希表 d[content]:
//     「abcd」 -> [「root/a/1.txt」, 「root/c/3.txt」]  (长度 2 > 1)
//     「efgh」 -> [「root/a/2.txt」]                   (长度 1, 忽略)
//   输出: [[「root/a/1.txt」, 「root/c/3.txt」]]
//
// 【复杂度分析】
// 时间复杂度 O(L)，空间复杂度 O(L)，其中 L 为 paths 中所有字符串的总字符长度。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<string>> findDuplicate(vector<string>& paths) {
        unordered_map<string, vector<string>> d;
        for (auto& p : paths) {
            // 按空格切分目录路径与各文件条目
            auto ps = split(p, ' ');
            for (int i = 1; i < ps.size(); ++i) {
                int j = ps[i].find('(');
                // 根据左括号位置截取括号内的文件内容
                auto content = ps[i].substr(j + 1, ps[i].size() - j - 2);
                auto name = ps[0] + '/' + ps[i].substr(0, j);
                // 以文件内容为键，将拼接好的完整路径加入哈希表
                d[content].push_back(name);
            }
        }
        vector<vector<string>> ans;
        for (auto& [_, e] : d) {
            // 仅保留至少包含两个重复文件的路径组
            if (e.size() > 1) {
                ans.push_back(e);
            }
        }
        return ans;
    }

    vector<string> split(string& s, char c) {
        vector<string> res;
        stringstream ss(s);
        string t;
        while (getline(ss, t, c)) {
            res.push_back(t);
        }
        return res;
    }
};