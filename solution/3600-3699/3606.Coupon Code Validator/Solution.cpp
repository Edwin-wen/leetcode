// clang-format off
// ============================================================================
// 3606. 优惠券校验器 - 方法一：模拟
//
// 【算法思路】
// 用哈希集合保存四个合法业务类别：electronics、grocery、pharmacy、restaurant（恰好按字典序排列）。
// 遍历所有优惠券，筛选同时满足 isActive[i] 为真、业务类别合法、且 code[i] 非空且仅含字母数字或下划线的下标加入 idx。
// 对有效下标按 (businessLine[i], code[i]) 升序排序，最后依次取出对应的 code[i] 返回。
//
// 【图示推演】
// 以 code = [「SAVE20」,「」,「PHARMA5」,「SAVE@20」] 为例：
// i=0: 激活+restaurant+合法字符 -> 有效
// i=1: code 为空 -> 无效；i=3: 含 '@' -> 无效
// i=2: 激活+pharmacy+合法字符 -> 有效
// 按 (businessLine, code) 排序：pharmacy < restaurant -> [「PHARMA5」, 「SAVE20」]
//
// 【复杂度分析】
// 时间复杂度 O(n log n + L)，空间复杂度 O(n)，其中 n 为优惠券数，L 为字符串总长。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<string> validateCoupons(vector<string>& code, vector<string>& businessLine, vector<bool>& isActive) {
        vector<int> idx;
        unordered_set<string> bs = {"electronics", "grocery", "pharmacy", "restaurant"};

        for (int i = 0; i < code.size(); ++i) {
            const string& c = code[i];
            const string& b = businessLine[i];
            bool a = isActive[i];
            // 同时校验激活状态、合法业务类别及标识符字符合法性
            if (a && bs.count(b) && check(c)) {
                idx.push_back(i);
            }
        }

        // 按业务类别升序为第一关键字、标识符字典序升序为第二关键字排序
        sort(idx.begin(), idx.end(), [&](int i, int j) {
            if (businessLine[i] != businessLine[j]) return businessLine[i] < businessLine[j];
            return code[i] < code[j];
        });

        vector<string> ans;
        for (int i : idx) {
            ans.push_back(code[i]);
        }
        return ans;
    }

private:
    bool check(const string& s) {
        if (s.empty()) return false;
        // 校验标识符仅包含字母、数字或下划线
        for (char c : s) {
            if (!isalnum(c) && c != '_') {
                return false;
            }
        }
        return true;
    }
};
