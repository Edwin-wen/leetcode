// ============================================================================
// 1415. 长度为 n 的开心字符串中字典序第 k 小的字符串 - 方法一：DFS
// 【算法思路】
// 按 「a」、「b」、「c」 的字典序进行深度优先搜索，每次仅追加与当前串尾不同的字符，从而按字典序依次生成所有长度为 n 的开心字符串。
// 当已收集的结果数达到 k 时立即剪枝返回；搜索结束后若总数不足 k 返回空串，否则返回第 k - 1 个字符串。
// 【图示推演】
// 以 n = 3, k = 9 为例：
// a 开头：aba, abc, aca, acb（4 个）
// b 开头：bab, bac, bca, bcb（4 个，累计 8 个）
// c 开头：第 1 个为 cab（第 9 个），达到 k=9 剪枝返回 「cab」
// 【复杂度分析】
// 时间复杂度：O(n * min(k, 3 * 2^(n-1)))；空间复杂度：O(n * k)。
// ============================================================================

impl Solution {
    pub fn get_happy_string(n: i32, k: i32) -> String {
        let mut ans = Vec::new();
        let mut s = String::new();
        let mut k = k;

        fn dfs(n: i32, s: &mut String, ans: &mut Vec<String>, k: &mut i32) {
            // 长度达到 n，收集一个合法开心字符串
            if s.len() == n as usize {
                ans.push(s.clone());
                return;
            }
            // 已收集满 k 个时剪枝提前返回
            if ans.len() >= *k as usize {
                return;
            }
            for c in "abc".chars() {
                // 保证相邻字符不同，按字典序递归回溯
                if s.is_empty() || s.chars().last() != Some(c) {
                    s.push(c);
                    dfs(n, s, ans, k);
                    s.pop();
                }
            }
        }

        dfs(n, &mut s, &mut ans, &mut k);
        if ans.len() < k as usize {
            "".to_string()
        } else {
            ans[(k - 1) as usize].clone()
        }
    }
}
