// ============================================================================
// 1898. 可移除字符的最大数目 - 方法一：二分答案 + 双指针子序列检验
//
// 【题目描述】
// 给你两个字符串 s 和 p ，其中 p 是 s 的一个 子序列 。同时，给你一个元素 互不相同 且下标 从 0 开始 计数的整数数组 removable ，该数组是 s 中下标的一个子集（s 的下标也 从 0 开始 计数）。
//
// 请你找出一个整数 k（0 ），选出 removable 中的 前 k 个下标，然后从 s 中移除这些下标对应的 k 个字符。整数 k 需满足：在执行完上述步骤后， p 仍然是 s 的一个 子序列 。更正式的解释是，对于每个 0 ，先标记出位于 s[removable[i]] 的字符，接着移除所有标记过的字符，然后检查 p 是否仍然是 s 的一个子序列。
//
// 返回你可以找出的 最大 k ，满足在移除字符后 p 仍然是 s 的一个子序列。
//
// 字符串的一个 子序列 是一个由原字符串生成的新字符串，生成过程中可能会移除原字符串中的一些字符（也可能不移除）但不改变剩余字符之间的相对顺序。
//
// 示例 1：
//
// 输入：s = "abcacb", p = "ab", removable = [3,1,0]
// 输出：2
// 解释：在移除下标 3 和 1 对应的字符后，"abcacb" 变成 "accb" 。
// "ab" 是 "accb" 的一个子序列。
// 如果移除下标 3、1 和 0 对应的字符后，"abcacb" 变成 "ccb" ，那么 "ab" 就不再是 s 的一个子序列。
// 因此，最大的 k 是 2 。
//
// 示例 2：
//
// 输入：s = "abcbddddd", p = "abcd", removable = [3,2,1,4,5,6]
// 输出：1
// 解释：在移除下标 3 对应的字符后，"abcbddddd" 变成 "abcddddd" 。
// "abcd" 是 "abcddddd" 的一个子序列。
//
// 示例 3：
//
// 输入：s = "abcab", p = "abc", removable = [0,1,2,3,4]
// 输出：0
// 解释：如果移除数组 removable 的第一个下标，"abc" 就不再是 s 的一个子序列。
//
// 提示：
//
// - 1
//
// - 0
//
// - 0
//
// - p 是 s 的一个 子字符串
//
// - s 和 p 都由小写英文字母组成
//
// - removable 中的元素 互不相同
//
// 【算法思路】
// 移除的字符越多，p 越难保持为 s 的子序列，因此合法的 k 具有单调性，可在 [0, removable.length] 范围内二分查找最大可行 k。
// 检验函数 check(k) 将 removable 前 k 个下标标记为已删除，然后用双指针 i、j 扫描 s 与 p，跳过已标记下标，判断能否匹配完整个 p。
//
// 【图示推演】
// 示例: s = 「abcacb」, p = 「ab」, removable = [3, 1, 0], [l=0, r=3]
// mid=2: 移除下标 3,1 得 「a_c_cb」, 双指针匹配 「ab」 成功 -> l=2, [2,3]
// mid=3: 移除下标 3,1,0 得 「__c_cb」, 无法匹配 'a' -> r=2, 结束返回 2
//
// 【复杂度分析】
// - 时间复杂度：O((|s| + |p|) * log |removable|)，每次二分检验线性扫描字符串。
// - 空间复杂度：O(|s|)，用于标记已移除字符的布尔数组。
// ============================================================================

impl Solution {
    pub fn maximum_removals(s: String, p: String, removable: Vec<i32>) -> i32 {
        let m = s.len();
        let n = p.len();
        let s: Vec<char> = s.chars().collect();
        let p: Vec<char> = p.chars().collect();
        let mut l = 0;
        let mut r = removable.len();

        let check = |k: usize| -> bool {
            let mut rem = vec![false; m];
            for i in 0..k {
                // 标记 removable 前 k 个下标为已移除
                rem[removable[i] as usize] = true;
            }
            let mut i = 0;
            let mut j = 0;
            while i < m && j < n {
                // 双指针忽略已移除位置检验子序列匹配
                if !rem[i] && s[i] == p[j] {
                    j += 1;
                }
                i += 1;
            }
            j == n
        };

        while l < r {
            // 取上中位数二分查找最大可移除数量
            let mid = (l + r + 1) / 2;
            if check(mid) {
                l = mid;
            } else {
                r = mid - 1;
            }
        }

        l as i32
    }
}
