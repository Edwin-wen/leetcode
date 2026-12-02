// clang-format off
// ============================================================================
// 1096. 花括号展开 II - 方法一：递归
//
// 【算法思路】
// 表达式由小写字母、逗号（并集）和嵌套花括号（分组与连接）构成。由于表达式长度不超过 60，可通过递归逐层消去最内层花括号。
// 每次寻找第一个右花括号 '}' 及其向左匹配的左花括号 '{'，将括号内按逗号拆分成若干选项 b_i，分别与前缀 a、后缀 c 拼接成 a + b_i + c 后继续递归；当不再含花括号时加入集合去重，最后按字典序排序返回。
//
// 【图示推演】
// expression = 「{a,b}{c,{d,e}}」
//   1) 首个 '}' 对应 「{a,b}」 -> 拆成 「a{c,{d,e}}」 与 「b{c,{d,e}}」
//   2) 「a{c,{d,e}}」 首个 '}' 对应 「{d,e}」 -> 拆成 「a{c,d}」 与 「a{c,e}」
//   3) 继续展开 「{c,d}」、「{c,e}」 得 ac, ad, ae；同理另一支得 bc, bd, be
// 去重排序结果：[「ac」, 「ad」, 「ae」, 「bc」, 「bd」, 「be」]
//
// 【复杂度分析】
// 时间复杂度 O(3^(n/6))，空间复杂度 O(n * 3^(n/7))，其中 n 为表达式长度。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<string> braceExpansionII(string expression) {
        dfs(expression);
        return vector<string>(s.begin(), s.end());
    }

private:
    set<string> s;

    void dfs(string exp) {
        // 查找第一个右花括号 '}' 作为最内层可展开括号的右边界
        int j = exp.find_first_of('}');
        if (j == string::npos) {
            s.insert(exp);
            return;
        }
        // 从 j 向左找最近的 '{'，分离前缀 a 与后缀 c
        int i = exp.rfind('{', j);
        string a = exp.substr(0, i);
        string c = exp.substr(j + 1);
        stringstream ss(exp.substr(i + 1, j - i - 1));
        string b;
        while (getline(ss, b, ',')) {
            // 按逗号切分括号内的子选项 b，与前后缀拼接后递归展开
            dfs(a + b + c);
        }
    }
};