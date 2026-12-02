// ============================================================================
// 17. 电话号码的字母组合 - 方法二：DFS
//
// 【算法思路】
// 为了避免方法一在逐层扩展时保存所有中间前缀列表，可改用深度优先搜索（回溯）按单个路径生成组合；输入为空时直接返回空列表。
// 维护当前路径字符串 t 与递归下标 i：当 i 到达 digits 末尾时，说明已为每位数字选定字母，将路径加入答案并回溯。
// 否则取出 digits[i] 对应的字母集合，依次将每个字母追加到路径 t 末尾、递归处理 i + 1，返回后再弹出末尾字母恢复现场。
//
// 【图示推演】
// 示例：digits = 「23」
// dfs(0): 选 'a' -> dfs(1): 选 'd' -> 「ad」；回溯选 'e' -> 「ae」；选 'f' -> 「af」
// 回溯至 dfs(0): 换选 'b' -> 生成 「bd」,「be」,「bf」；换选 'c' -> 生成 「cd」,「ce」,「cf」
//
// 【复杂度分析】
// - 时间复杂度：O(n * 4^n)，共有最多 4^n 个叶节点，每次到达叶节点拷贝长度为 n 的路径。
// - 空间复杂度：O(n)，仅占用深度为 n 的递归调用栈与当前路径缓冲（不计返回结果）。
// ============================================================================

impl Solution {
    pub fn letter_combinations(digits: String) -> Vec<String> {
        let d = ["abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"];
        let mut ans = Vec::new();
        let mut t = String::new();
        // 空字符串特判返回空向量
        if digits.is_empty() {
            return ans;
        }
        Solution::dfs(&digits, &d, &mut t, &mut ans, 0);
        ans
    }

    fn dfs(digits: &String, d: &[&str; 8], t: &mut String, ans: &mut Vec<String>, i: usize) {
        // 递归深度等于输入长度时克隆保存当前路径
        if i >= digits.len() {
            ans.push(t.clone());
            return;
        }
        let s = d[((digits.chars().nth(i).unwrap() as u8) - b'2') as usize];
        for c in s.chars() {
            // 追加字符递归下一位，返回后 pop 恢复状态
            t.push(c);
            Solution::dfs(digits, d, t, ans, i + 1);
            t.pop();
        }
    }
}
