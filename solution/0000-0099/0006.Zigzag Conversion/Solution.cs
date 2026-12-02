// ============================================================================
// 6. Z 字形变换 - 方法一：模拟
//
// 【算法思路】
// 按 Z 字形写入矩阵后最终仍需按行拼接输出，列号本身并不影响答案，只需关注每个字符所属的行号及其在行内的先后顺序。
// 准备 numRows 个行容器 g，用行下标 i（初值 0）和方向步长 k（初值 -1）遍历字符串 s：每次将字符放入第 i 行。
// 当到达首行 i == 0 或末行 i == numRows - 1 时，将方向 k 取反（k = -k），再执行 i += k。需注意当 numRows == 1 时直接返回原串，防止无界转向越界。
//
// 【图示推演】
// 示例：s = 「PAYPALISHIRING」, numRows = 3
// 行0: P   A   H   N    (i=0 时 k 翻转为 +1)
// 行1: A P L S I I G
// 行2: Y   I   R        (i=2 时 k 翻转为 -1)
// 逐行拼接：g[0]+g[1]+g[2] = 「PAHNAPLSIIGYIR」
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个字符依次追加与拼接各一次，n 为字符串长度。
// - 空间复杂度：O(n)，用于存储各行的字符序列。
// ============================================================================

public class Solution {
    public string Convert(string s, int numRows) {
        // 行数为 1 时无需变换，直接返回原串
        if (numRows == 1) {
            return s;
        }
        int n = s.Length;
        StringBuilder[] g = new StringBuilder[numRows];
        for (int j = 0; j < numRows; ++j) {
            g[j] = new StringBuilder();
        }
        // i 为当前行号，k 初值设为 -1 使其在第 0 行立刻翻转为向下
        int i = 0, k = -1;
        foreach (char c in s.ToCharArray()) {
            g[i].Append(c);
            // 在首行或末行拐点处反转方向步长 k
            if (i == 0 || i == numRows - 1) {
                k = -k;
            }
            i += k;
        }
        StringBuilder ans = new StringBuilder();
        // 逐行合并 StringBuilder 内容并转为字符串
        foreach (StringBuilder t in g) {
            ans.Append(t);
        }
        return ans.ToString();
    }
}
