// ============================================================================
// 3. 无重复字符的最长子串 - 方法一：滑动窗口
//
// 【算法思路】
// 维护一个不含重复字符的滑动窗口 [l, r]，并用计数数组或哈希表记录窗口内各字符的出现次数。
// 右指针 r 依次向右扩展并增加 s[r] 的计数；若 cnt[s[r]] > 1 说明新字符与窗口内已有字符重复，此时不断右移左指针 l 并减少 s[l] 的计数，直到 s[r] 的计数降回 1。
// 每次调整合法后，当前窗口即为以 r 结尾的最长无重复子串，用 r - l + 1 更新全局最大长度。
//
// 【图示推演】
// 示例：s = 「abcabcbb」
// r=0..2: 窗口「abc」无重复，ans = 3
// r=3(a): 窗口「abca」出现重复 a -> 左移 l=1 得「bca」，len=3
// r=4(b): 窗口「bcab」出现重复 b -> 左移 l=2 得「cab」，len=3
// 最终返回最大长度 3
//
// 【复杂度分析】
// - 时间复杂度：O(n)，左右指针各自最多遍历字符串一次，n 为字符串长度。
// - 空间复杂度：O(|Σ|)，|Σ| 为字符集大小（ASCII 固定表为 O(128)）。
// ============================================================================

class Solution {
    func lengthOfLongestSubstring(_ s: String) -> Int {
        let n = s.count
        var ans = 0
        // 数组 cnt 记录窗口内字符频次
        var cnt = [Int](repeating: 0, count: 128)
        var l = 0
        let sArray = Array(s)
        for r in 0..<n {
            cnt[Int(sArray[r].asciiValue!)] += 1
            // 当前字符频次超过 1 时收缩左端 l
            while cnt[Int(sArray[r].asciiValue!)] > 1 {
                cnt[Int(sArray[l].asciiValue!)] -= 1
                l += 1
            }
            // 更新最长合法窗口长度
            ans = max(ans, r - l + 1)
        }
        return ans
    }
}
