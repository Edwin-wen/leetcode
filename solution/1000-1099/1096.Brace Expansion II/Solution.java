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
    private TreeSet<String> s = new TreeSet<>();

    public List<String> braceExpansionII(String expression) {
        dfs(expression);
        return new ArrayList<>(s);
    }

    private void dfs(String exp) {
        // 寻找首个右花括号，不存在则将纯字母串加入有序集合 TreeSet
        int j = exp.indexOf('}');
        if (j == -1) {
            s.add(exp);
            return;
        }
        // 向左定位配对的左花括号，截取前缀 a 与后缀 c
        int i = exp.lastIndexOf('{', j);
        String a = exp.substring(0, i);
        String c = exp.substring(j + 1);
        // 遍历括号内部按逗号切分的选项并递归处理
        for (String b : exp.substring(i + 1, j).split(",")) {
            dfs(a + b + c);
        }
    }
}