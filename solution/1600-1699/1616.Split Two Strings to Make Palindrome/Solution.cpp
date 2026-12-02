// clang-format off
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
// clang-format on

class Solution {
public:
    bool checkPalindromeFormation(string a, string b) {
        // 分别尝试 aprefix + bsuffix 与 bprefix + asuffix 两种组合
        return check1(a, b) || check1(b, a);
    }

private:
    bool check1(string& a, string& b) {
        int i = 0, j = b.size() - 1;
        // 双指针从 a 头部和 b 尾部向中间贪心匹配相同字符
        while (i < j && a[i] == b[j]) {
            ++i;
            --j;
        }
        // 若未交叉，则中间段 a[i..j] 或 b[i..j] 须本身为回文串
        return i >= j || check2(a, i, j) || check2(b, i, j);
    }

    bool check2(string& a, int i, int j) {
        while (i <= j && a[i] == a[j]) {
            ++i;
            --j;
        }
        return i >= j;
    }
};