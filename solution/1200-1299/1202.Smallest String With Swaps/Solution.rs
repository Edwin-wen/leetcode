// ============================================================================
// 1202. 交换字符串中的元素 - 方法一：并查集 + 分组排序
// 【题目描述】
// 给你一个字符串 s，以及该字符串中的一些「索引对」数组 pairs，其中 pairs[i] = [a, b] 表示字符串中的两个索引（编号从 0 开始）。
//
// 你可以 任意多次交换 在 pairs 中任意一对索引处的字符。
//
// 返回在经过若干次交换后，s 可以变成的按字典序最小的字符串。
//
// 示例 1:
//
// 输入：s = "dcab", pairs = [[0,3],[1,2]]
// 输出："bacd"
// 解释：
// 交换 s[0] 和 s[3], s = "bcad"
// 交换 s[1] 和 s[2], s = "bacd"
//
// 示例 2：
//
// 输入：s = "dcab", pairs = [[0,3],[1,2],[0,2]]
// 输出："abcd"
// 解释：
// 交换 s[0] 和 s[3], s = "bcad"
// 交换 s[0] 和 s[2], s = "acbd"
// 交换 s[1] 和 s[2], s = "abcd"
//
// 示例 3：
//
// 输入：s = "cba", pairs = [[0,1],[1,2]]
// 输出："abc"
// 解释：
// 交换 s[0] 和 s[1], s = "bca"
// 交换 s[1] 和 s[2], s = "bac"
// 交换 s[0] 和 s[1], s = "abc"
//
// 提示：
//
// - 1 <= s.length <= 10^5
//
// - 0 <= pairs.length <= 10^5
//
// - 0 <= pairs[i][0], pairs[i][1] < s.length
//
// - s 中只含有小写英文字母
//
// 【算法思路】
// 1. 可交换关系具有传递性：用并查集将 pairs 中所有可互换的下标合并到同一连通分量，同一分量内的字符可以任意重排。
// 2. 按连通分量的根节点收集对应字符并逆序排序（便于 O(1) 从尾部弹出最小字符），再按原下标顺序从各自分量末尾弹出最小字符拼成字典序最小的字符串。
// 【图示推演】
// s = 「dcab」, pairs = [[0,3], [1,2]]
// 并查集连通分量: {0, 3} 字符 ['d','b'], {1, 2} 字符 ['c','a']
// 各自逆序排序: {0,3}->['d','b'], {1,2}->['c','a']
// 按 i=0..3 依次从尾弹出: 'b', 'a', 'c', 'd' -> 「bacd」
// 【复杂度分析】
// 时间复杂度：O(n log n + m * alpha(n))，n 为串长，m 为 pairs 长度；空间复杂度：O(n)。
// ============================================================================

impl Solution {
    #[allow(dead_code)]
    pub fn smallest_string_with_swaps(s: String, pairs: Vec<Vec<i32>>) -> String {
        let n = s.as_bytes().len();
        let s = s.as_bytes();
        let mut disjoint_set: Vec<usize> = vec![0; n];
        let mut str_vec: Vec<Vec<u8>> = vec![Vec::new(); n];
        let mut ret_str = String::new();

        // Initialize the disjoint set
        for i in 0..n {
            disjoint_set[i] = i;
        }

        // Union the pairs
        for pair in pairs {
            // 合并所有可交换下标所属的连通分量
            Self::union(pair[0] as usize, pair[1] as usize, &mut disjoint_set);
        }

        // Initialize the return vector
        for (i, c) in s.iter().enumerate() {
            let p_c = Self::find(i, &mut disjoint_set);
            str_vec[p_c].push(*c);
        }

        // Sort the return vector in reverse order
        for cur_vec in &mut str_vec {
            // 对每个分量的字符排序并反转，使最小字符位于末尾
            cur_vec.sort();
            cur_vec.reverse();
        }

        // Construct the return string
        for i in 0..n {
            let index = Self::find(i, &mut disjoint_set);
            // 按原索引顺序从所属分量末尾弹出最小字符
            ret_str.push(str_vec[index].last().unwrap().clone() as char);
            str_vec[index].pop();
        }

        ret_str
    }

    #[allow(dead_code)]
    fn find(x: usize, d_set: &mut Vec<usize>) -> usize {
        if d_set[x] != x {
            d_set[x] = Self::find(d_set[x], d_set);
        }
        d_set[x]
    }

    #[allow(dead_code)]
    fn union(x: usize, y: usize, d_set: &mut Vec<usize>) {
        let p_x = Self::find(x, d_set);
        let p_y = Self::find(y, d_set);
        d_set[p_x] = p_y;
    }
}
