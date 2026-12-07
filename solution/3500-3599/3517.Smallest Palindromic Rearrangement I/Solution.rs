// ============================================================================
// 3517. 最小回文排列 I - 方法一：计数
// 【算法思路】
// 回文字符串左右对称，因此只需确定前半部分的字符排列即可唯一确定整个回文串，且前半部分字典序最小等价于整体字典序最小。
// 统计 26 个小写字母的出现频次 cnt，按字母表从 'a' 到 'z' 遍历：将每个字符的 floor(cnt / 2) 个依次追加到前半部分 t，若某字符剩余 1 次则记为唯一中心字符 ch。
// 最后按 t + ch + reverse(t) 拼接即可得到字典序最小的回文排列。
// 【图示推演】
// 以 s = 「babab」 为例：
// 1. 频次统计：cnt['a'] = 2, cnt['b'] = 3
// 2. 构造前半部分：'a' 取 2/2=1 个 -> t = 「a」；'b' 取 3/2=1 个 -> t = 「ab」，剩余 1 个 'b' 作中心 ch = 「b」
// 3. 镜像拼接：t + ch + reverse(t) = 「ab」 + 「b」 + 「ba」 = 「abbba」
// 【复杂度分析】
// 时间复杂度：O(n + |Σ|)，其中 n 为字符串长度，|Σ| = 26 为字符集大小。
// 空间复杂度：O(|Σ|)，计数数组占用常数空间（不计返回值空间）。
// ============================================================================

impl Solution {
    pub fn smallest_palindrome(s: String) -> String {
        // 统计 26 个小写字母频次
        let mut cnt = vec![0; 26];
        for c in s.bytes() {
            cnt[(c - b'a') as usize] += 1;
        }

        let mut t = String::new();
        let mut ch = String::new();

        for i in 0..26 {
            // 按字典序取一半频次构造回文串前半部分
            let v = cnt[i] / 2;
            if v > 0 {
                t.extend(std::iter::repeat((b'a' + i as u8) as char).take(v as usize));
            }
            cnt[i] -= v * 2;
            if cnt[i] == 1 {
                // 记录唯一奇数次字符作为中心字符
                ch.push((b'a' + i as u8) as char);
            }
        }

        let mut ans = t.clone();
        ans.push_str(&ch);

        // 反转前半部分并追加形成完整回文
        let rev: String = t.chars().rev().collect();
        ans.push_str(&rev);

        ans
    }
}
