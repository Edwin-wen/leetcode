// clang-format off
// ============================================================================
// 1233. 删除子文件夹 - 方法一：排序
//
// 【算法思路】
// 将所有文件夹路径按字典序升序排序后，任意父文件夹必然排在它的所有子文件夹之前，且紧邻其后的子文件夹一定以「父路径 + '/'」为前缀。
// 维护答案列表 ans，初始放入 folder[0]；顺序扫描剩余路径 f，仅需将其与 ans 中最后一个保留的父路径比较。
// 若 f 不以 ans.back() + '/' 开头，说明 f 不是任何已保留路径的子文件夹，将其加入 ans。
//
// 【图示推演】
// 排序后: [「/a」, 「/a/b」, 「/c/d」, 「/c/d/e」, 「/c/f」]
// ans = [「/a」]
// 扫描 「/a/b」: 前缀匹配 「/a/」 -> 跳过
// 扫描 「/c/d」: 不匹配 -> ans = [「/a」, 「/c/d」]
// 扫描 「/c/d/e」: 前缀匹配 「/c/d/」 -> 跳过; 「/c/f」: 不匹配 -> 加入
//
// 【复杂度分析】
// 时间复杂度：O(mn log n)，其中 n 为文件夹数量，m 为路径最大长度，排序占主导。
// 空间复杂度：O(m)，用于字符串比较或排序栈开销（不含返回值）。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<string> removeSubfolders(vector<string>& folder) {
        // 按字典序排序，使父文件夹排在子文件夹之前
        sort(folder.begin(), folder.end());
        vector<string> ans = {folder[0]};
        for (int i = 1; i < folder.size(); ++i) {
            int m = ans.back().size();
            int n = folder[i].size();
            // 判断当前路径是否不以最后一个保留路径加斜杠为前缀，若是则保留
            if (m >= n || !(ans.back() == folder[i].substr(0, m) && folder[i][m] == '/')) {
                ans.emplace_back(folder[i]);
            }
        }
        return ans;
    }
};