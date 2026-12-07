// clang-format off
// ============================================================================
// 609. 在系统中查找重复文件 - 方法一：哈希表
//
// 【题目描述】
// 给你一个目录信息列表 paths ，包括目录路径，以及该目录中的所有文件及其内容，请你按路径返回文件系统中的所有重复文件。答案可按 任意顺序 返回。
//
// 一组重复的文件至少包括 两个 具有完全相同内容的文件。
//
// 输入 列表中的单个目录信息字符串的格式如下：
//
// - "root/d1/d2/.../dm f1.txt(f1_content) f2.txt(f2_content) ... fn.txt(fn_content)"
//
// 这意味着，在目录 root/d1/d2/.../dm 下，有 n 个文件 ( f1.txt, f2.txt ... fn.txt ) 的内容分别是 ( f1_content, f2_content ... fn_content ) 。注意：n >= 1 且 m >= 0 。如果 m = 0 ，则表示该目录是根目录。
//
// 输出 是由 重复文件路径组 构成的列表。其中每个组由所有具有相同内容文件的文件路径组成。文件路径是具有下列格式的字符串：
//
// - "directory_path/file_name.txt"
//
// 示例 1：
//
// 输入：paths = ["root/a 1.txt(abcd) 2.txt(efgh)","root/c 3.txt(abcd)","root/c/d 4.txt(efgh)","root 4.txt(efgh)"]
// 输出：[["root/a/2.txt","root/c/d/4.txt","root/4.txt"],["root/a/1.txt","root/c/3.txt"]]
//
// 示例 2：
//
// 输入：paths = ["root/a 1.txt(abcd) 2.txt(efgh)","root/c 3.txt(abcd)","root/c/d 4.txt(efgh)"]
// 输出：[["root/a/2.txt","root/c/d/4.txt"],["root/a/1.txt","root/c/3.txt"]]
//
// 提示：
//
// - 1 <= paths.length <= 2 * 10^4
//
// - 1 <= paths[i].length <= 3000
//
// - 1 <= sum(paths[i].length) <= 5 * 10^5
//
// - paths[i] 由英文字母、数字、字符 '/'、'.'、'('、')' 和 ' ' 组成
//
// - 你可以假设在同一目录中没有任何文件或目录共享相同的名称。
//
// - 你可以假设每个给定的目录信息代表一个唯一的目录。目录路径和文件信息用单个空格分隔。
//
// 进阶：
//
// - 假设您有一个真正的文件系统，您将如何搜索文件？广度搜索还是宽度搜索？
//
// - 如果文件内容非常大（GB级别），您将如何修改您的解决方案？
//
// - 如果每次只能读取 1 kb 的文件，您将如何修改解决方案？
//
// - 修改后的解决方案的时间复杂度是多少？其中最耗时的部分和消耗内存的部分是什么？如何优化？
//
// - 如何确保您发现的重复文件不是误报？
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