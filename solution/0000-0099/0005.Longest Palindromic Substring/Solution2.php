// ============================================================================
// 5. 最长回文子串 - 方法二：枚举回文中间点
//
// 【题目描述】
// 给你一个字符串 s，找到 s 中最长的 回文 子串。
//
// 示例 1：
//
// 输入：s = "babad"
// 输出："bab"
// 解释："aba" 同样是符合题意的答案。
//
// 示例 2：
//
// 输入：s = "cbbd"
// 输出："bb"
//
// 提示：
//
// - 1 <= s.length <= 1000
//
// - s 仅由数字和英文字母组成
//
// 【算法思路】
// 回文串关于中心对称，长度为 n 的字符串共有 2n - 1 个中心（单个字符中心 i 对应奇数长度回文，双字符间隙 (i, i + 1) 对应偶数长度回文）。
// 枚举每个位置 i，分别以 (i, i) 和 (i, i + 1) 作为中心向两侧扩展，直到越界或左右字符不再相等，返回扩展得到的最长回文长度 t。
// 若 t 超过当前最大长度 mx，则更新 mx = t，并根据中心位置反推左起点 start = i - ((t - 1) >> 1)。
//
// 【图示推演】
// 示例：s = 「cbbd」
// i=0: f(0,0)=1, f(0,1)=0
// i=1: f(1,1)=1, f(1,2) 向外扩 s[1]==s[2]=='b' -> len=2, start = 1 - (1>>1) = 1 (「bb」)
// i=2: f(2,2)=1, f(2,3)=0 -> 最终返回 「bb」
//
// 【复杂度分析】
// - 时间复杂度：O(n^2)，共枚举 O(n) 个中心，每次中心扩展最多耗时 O(n)。
// - 空间复杂度：O(1)，仅使用常数级指针与变量。
// ============================================================================

class Solution {
    /**
     * @param string $s
     * @return string
     */
    function longestPalindrome($s) {
        $start = 0;
        $maxLength = 0;

        // 枚举每个位置作为回文中心，兼顾奇偶长度
        for ($i = 0; $i < strlen($s); $i++) {
            $len1 = $this->expandFromCenter($s, $i, $i);
            $len2 = $this->expandFromCenter($s, $i, $i + 1);

            $len = max($len1, $len2);

            // 若当前扩展长度更优，更新起始下标与最大长度
            if ($len > $maxLength) {
                // 由中心下标 i 和长度 len 反推左起点
                $start = $i - intval(($len - 1) / 2);
                $maxLength = $len;
            }
        }

        return substr($s, $start, $maxLength);
    }

    function expandFromCenter($s, $left, $right) {
        // 左右指针同步外扩直到越界或字符不等
        while ($left >= 0 && $right < strlen($s) && $s[$left] === $s[$right]) {
            $left--;
            $right++;
        }

        return $right - $left - 1;
    }
}
