// ============================================================================
// 179. 最大数 - 方法一：自定义排序
//
// 【题目描述】
// 给定一组非负整数 nums，重新排列每个数的顺序（每个数不可拆分）使之组成一个最大的整数。
//
// 注意：输出结果可能非常大，所以你需要返回一个字符串而不是整数。
//
// 示例 1：
//
// 输入：nums = [10,2]
// 输出："210"
//
// 示例 2：
//
// 输入：nums = [3,30,34,5,9]
// 输出："9534330"
//
// 提示：
//
// - 1 <= nums.length <= 100
//
// - 0 <= nums[i] <= 10^9
//
// 【算法思路】
// 不能直接按数值或普通字典序排序（例如 9 与 98，数值 98 更大，但拼接时 「9」+「98」=「998」 > 「98」+「9」=「989」）。
// 定义全序比较关系：对任意两数对应的字符串 a 和 b，若拼接结果 a + b > b + a，则 a 应排在 b 前面（该关系满足传递性，可证明构成严格弱序）。
// 按此自定义比较规则降序排序后顺次拼接；若排序后首个元素为 「0」，说明所有元素均为 0，直接返回 「0」 避免输出多个前导零。
//
// 【图示推演】
// nums = [3, 30, 34, 5, 9]
//   两两拼接比较: 「9」+「5」=「95」>「59」; 「34」+「3」=「343」>「334」; 「3」+「30」=「330」>「303」
//   排序后序列: [「9」, 「5」, 「34」, 「3」, 「30」]
//   拼接结果: 「9534330」 (首位非 「0」)
//
// 【复杂度分析】
// 时间复杂度：O(n log n * k)，n 为数组长度，k 为数字平均十进制位数（每次字符串比较耗时 O(k)）。
// 空间复杂度：O(n * k)，用于存储所有数字转换后的字符串。
//
// 【语言实现说明】
// 自定义 Comparer 不拼接新字符串，而是通过递归错位指针比较两串（等价于比较 left+right 与 right+left）。
// ============================================================================

public class Comparer: IComparer<string> {
    public int Compare(string left, string right) {
        return Compare(left, right, 0, 0);
    }

    private int Compare(string left, string right, int lBegin, int rBegin) {
        var len = Math.Min(left.Length - lBegin, right.Length - rBegin);
        for (var i = 0; i < len; ++i) {
            if (left[lBegin + i] != right[rBegin + i]) {
                return left[lBegin + i] < right[rBegin + i] ? -1 : 1;
            }
        }

        if (left.Length - lBegin == right.Length - rBegin) {
            return 0;
        }
        // 当前对齐前缀相等而长度不同时，尾递归错位比较剩余后缀，等价于拼接比较且零内存分配
        if (left.Length - lBegin > right.Length - rBegin) {
            return Compare(left, right, lBegin + len, rBegin);
        }
        else {
            return Compare(left, right, lBegin, rBegin + len);
        }
    }
}

public class Solution {
    public string LargestNumber(int[] nums) {
        var sb = new StringBuilder();
        // 将数字转为字符串后使用自定义比较器降序排列
        var strs = nums.Select(n => n.ToString(CultureInfo.InvariantCulture)).OrderByDescending(s => s, new Comparer());

        var nonZeroOccurred = false;
        foreach (var str in strs) {
            // 跳过全零序列产生的多余前导 「0」
            if (!nonZeroOccurred && str == "0") continue;
            sb.Append(str);
            nonZeroOccurred = true;
        }
        return sb.Length == 0 ? "0" : sb.ToString();
    }
}
