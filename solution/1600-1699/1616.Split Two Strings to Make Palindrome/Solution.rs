// ============================================================================
// 1616. 分割两个字符串得到回文串 - 方法一：双指针
// 【算法思路】
// 要判断 aprefix + bsuffix 能否构成回文串，贪心地用双指针 i = 0（指向 a 头部）和 j = n - 1（指向 b 尾部）向中间匹配，只要 a[i] == b[j] 就同时收缩。
// 当匹配停止时：若 i >= j 说明已完全配对成功；否则剩余中间段 [i, j] 必须完全来自 a 或完全来自 b 且自身为回文串，即检查 a[i..j] 或 b[i..j] 是否回文。对称地再对 (b, a) 执行同样检查。
// 【图示推演】
// 以 a = 「ulacfd」, b = 「jizalu」 为例（n = 6）：
// check1(a, b)：i=0,j=5 a[0]='u'==b[5]='u'；i=1,j=4 'l'=='l'；i=2,j=3 'a'=='a'
// 收缩至 i=3, j=2（i >= j），说明 aprefix(「ula」) + bsuffix(「alu」) 已成回文
// 直接返回 true
// 【复杂度分析】
// 时间复杂度：O(n)，双指针与回文校验均为线性扫描。
// 空间复杂度：O(1)，仅使用常数级指针变量（Python 切片版本为 O(n)）。
// ============================================================================

impl Solution {
    pub fn check_palindrome_formation(a: String, b: String) -> bool {
        fn check1(a: &[u8], b: &[u8]) -> bool {
            let (mut i, mut j) = (0, b.len() - 1);
            // 双指针向中间匹配 a 的前缀与 b 的后缀
            while i < j && a[i] == b[j] {
                i += 1;
                j -= 1;
            }
            if i >= j {
                return true;
            }
            // 检查剩余中间子串 a[i..=j] 或 b[i..=j] 是否为回文
            check2(a, i, j) || check2(b, i, j)
        }

        fn check2(a: &[u8], mut i: usize, mut j: usize) -> bool {
            while i < j && a[i] == a[j] {
                i += 1;
                j -= 1;
            }
            i >= j
        }

        let a = a.as_bytes();
        let b = b.as_bytes();
        // 对称检验 (a, b) 与 (b, a) 两种分割方向
        check1(a, b) || check1(b, a)
    }
}
