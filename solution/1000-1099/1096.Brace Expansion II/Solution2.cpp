// clang-format off
// ============================================================================
// 1096. 花括号展开 II - 方法二：语法分析
//
// 【算法思路】
// 为避免方法一重复拼接并扫描后缀的开销，采用递归下降语法分析直接按文法从左到右一次求值：
// expr() 解析由逗号分隔的若干 term 并取并集；term() 解析连续小写字母或花括号子表达式 '{' expr '}' 构成的因子，并与当前集合做笛卡尔积连接。最后将顶层结果排序即可。
//
// 【图示推演】
// expression = 「a{b,c}{d,e}」
//   term() 从左到右读取因子并做笛卡尔积：
//   初始 res = {「」}
//   × 因子「a」      -> {「a」}
//   × 因子「{b,c}」  -> {「ab」, 「ac」}
//   × 因子「{d,e}」  -> {「abd」, 「abe」, 「acd」, 「ace」}
// 排序后返回有序列表。
//
// 【复杂度分析】
// 时间复杂度 O(n^2 * 3^(n/7))，空间复杂度 O(n * 3^(n/7))，其中 n 为表达式长度。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<string> braceExpansionII(string expression) {
        exp = std::move(expression);
        i = 0;
        set<string> ans = parseExpr();
        return vector<string>(ans.begin(), ans.end());
    }

private:
    string exp;
    int i = 0;

    // 解析并集表达式 expr：由逗号分隔的多个 term 组成
    set<string> parseExpr() {
        set<string> res = parseTerm();
        while (i < exp.size() && exp[i] == ',') {
            ++i;
            set<string> other = parseTerm();
            res.insert(other.begin(), other.end());
        }
        return res;
    }

    // 解析连接项 term：连续相接的字母串或花括号子表达式做笛卡尔积
    set<string> parseTerm() {
        set<string> res{""};
        while (i < (int) exp.size() && exp[i] != ',' && exp[i] != '}') {
            set<string> cur;
            if (exp[i] == '{') {
                ++i;
                cur = parseExpr();
                ++i;
            } else {
                int j = i + 1;
                while (j < (int) exp.size() && exp[j] >= 'a' && exp[j] <= 'z') {
                    ++j;
                }
                cur.insert(exp.substr(i, j - i));
                i = j;
            }
            set<string> nxt;
            // 将当前累积集合 res 与新因子集合 cur 做笛卡尔积拼接
            for (const string& a : res) {
                for (const string& b : cur) {
                    nxt.insert(a + b);
                }
            }
            res.swap(nxt);
        }
        return res;
    }
};
