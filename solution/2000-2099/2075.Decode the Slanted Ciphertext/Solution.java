// clang-format off
// ============================================================================
// 2075. 解码斜向换位密码 - 方法一：模拟
// 【题目描述】
// 字符串 originalText 使用 斜向换位密码 ，经由 行数固定 为 rows 的矩阵辅助，加密得到一个字符串 encodedText 。
//
// originalText 先按从左上到右下的方式放置到矩阵中。
//
// [图示见题面]
//
// 先填充蓝色单元格，接着是红色单元格，然后是黄色单元格，以此类推，直到到达 originalText 末尾。箭头指示顺序即为单元格填充顺序。所有空单元格用 ' ' 进行填充。矩阵的列数需满足：用 originalText 填充之后，最右侧列 不为空 。
//
// 接着按行将字符附加到矩阵中，构造 encodedText 。
//
// [图示见题面]
//
// 先把蓝色单元格中的字符附加到 encodedText 中，接着是红色单元格，最后是黄色单元格。箭头指示单元格访问顺序。
//
// 例如，如果 originalText = "cipher" 且 rows = 3 ，那么我们可以按下述方法将其编码：
//
// [图示见题面]
//
// 蓝色箭头标识 originalText 是如何放入矩阵中的，红色箭头标识形成 encodedText 的顺序。在上述例子中，encodedText = "ch ie pr" 。
//
// 给你编码后的字符串 encodedText 和矩阵的行数 rows ，返回源字符串 originalText 。
//
// 注意：originalText 不 含任何尾随空格 ' ' 。生成的测试用例满足 仅存在一个 可能的 originalText 。
//
// 示例 1：
//
// 输入：encodedText = "ch ie pr", rows = 3
// 输出："cipher"
// 解释：此示例与问题描述中的例子相同。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：encodedText = "iveo eed l te olc", rows = 4
// 输出："i love leetcode"
// 解释：上图标识用于编码 originalText 的矩阵。
// 蓝色箭头展示如何从 encodedText 找到 originalText 。
//
// 示例 3：
//
// [图示见题面]
//
// 输入：encodedText = "coding", rows = 1
// 输出："coding"
// 解释：由于只有 1 行，所以 originalText 和 encodedText 是相同的。
//
// 示例 4：
//
// [图示见题面]
//
// 输入：encodedText = " b ac", rows = 2
// 输出：" abc"
// 解释：originalText 不能含尾随空格，但它可能会有一个或者多个前置空格。
//
// 提示：
//
// - 0 <= encodedText.length <= 10^6
//
// - encodedText 仅由小写英文字母和 ' ' 组成
//
// - encodedText 是对某个 不含 尾随空格的 originalText 的一个有效编码
//
// - 1 <= rows <= 1000
//
// - 生成的测试用例满足 仅存在一个 可能的 originalText
//
// 【算法思路】
// 密文 encodedText 是按行拼接矩阵得到的，已知行数 rows，则矩阵列数 cols = len(encodedText) / rows。
// 矩阵坐标 (x, y) 对应一维字符串下标 x * cols + y。按加密顺序从第一行每一列 j = 0..cols-1 出发，
// 沿右下方对角线 (x+1, y+1) 依次读取字符拼接，最后去掉原文不含有的尾随空格即可。
// 【图示推演】
// 示例: encodedText = 「ch   ie   pr」, rows = 3, cols = 4
// 矩阵按行排列: 第0行「ch  」, 第1行「 ie 」, 第2行「  pr」
// j=0 对角线: (0,0)='c', (1,1)='i', (2,2)='p' -> 「cip」
// j=1 对角线: (0,1)='h', (1,2)='e', (2,3)='r' -> 「her」
// j=2,3 读出空格，去除尾随空格后返回 「cipher」
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为 encodedText 的长度，每个有效位置至多访问一次。
// 空间复杂度：O(n)，用于构造解码后的结果字符串。
// ============================================================================
// clang-format on

class Solution {
    public String decodeCiphertext(String encodedText, int rows) {
        StringBuilder ans = new StringBuilder();
        // 计算矩阵列数 cols
        int cols = encodedText.length() / rows;
        for (int j = 0; j < cols; ++j) {
            // 从首行各列出发沿右下方对角线依次读取字符
            for (int x = 0, y = j; x < rows && y < cols; ++x, ++y) {
                ans.append(encodedText.charAt(x * cols + y));
            }
        }
        // 删除末尾所有填充空格
        while (ans.length() > 0 && ans.charAt(ans.length() - 1) == ' ') {
            ans.deleteCharAt(ans.length() - 1);
        }
        return ans.toString();
    }
}