// clang-format off
// ============================================================================
// 1307. 口算难题 - 方法一：按列回溯 + 进位剪枝
// 【题目描述】
// 给你一个方程，左边用 words 表示，右边用 result 表示。
//
// 你需要根据以下规则检查方程是否可解：
//
// - 每个字符都会被解码成一位数字（0 - 9）。
//
// - 每对不同的字符必须映射到不同的数字。
//
// - 每个 words[i] 和 result 都会被解码成一个没有前导零的数字。
//
// - 左侧数字之和（words）等于右侧数字（result）。
//
// 如果方程可解，返回 True，否则返回 False。
//
// 示例 1：
//
// 输入：words = ["SEND","MORE"], result = "MONEY"
// 输出：true
// 解释：映射 'S'-> 9, 'E'->5, 'N'->6, 'D'->7, 'M'->1, 'O'->0, 'R'->8, 'Y'->'2'
// 所以 "SEND" + "MORE" = "MONEY" , 9567 + 1085 = 10652
//
// 示例 2：
//
// 输入：words = ["SIX","SEVEN","SEVEN"], result = "TWENTY"
// 输出：true
// 解释：映射 'S'-> 6, 'I'->5, 'X'->0, 'E'->8, 'V'->7, 'N'->2, 'T'->1, 'W'->'3', 'Y'->4
// 所以 "SIX" + "SEVEN" + "SEVEN" = "TWENTY" , 650 + 68782 + 68782 = 138214
//
// 示例 3：
//
// 输入：words = ["LEET","CODE"], result = "POINT"
// 输出：false
// 解释：不存在任何可能的映射满足该方程，因此我们返回 false。
// 请注意，两个不同的字符不能映射到同一个数字。
//
// 提示：
//
// - 2 <= words.length <= 5
//
// - 1 <= words[i].length, results.length <= 7
//
// - words[i], result 只含有大写英文字母
//
// - 表达式中使用的不同字符数最大为 10
//
// 【算法思路】
// 将 result 追加到 words 末尾，把方程转化为「前 totalRows-1 个单词之和减去最后一个单词等于 0」，并按竖式从低位列（col=0）向高位列逐列搜索。
// 每处理完一列（row == totalRows），当前列累加差值 bal 必须满足 bal % 10 == 0 才能向下一列进位 bal / 10，从而在低位即刻剪枝；同时维护字母与数字的双射并禁止多位数的最高位映射为 0。
// 【图示推演】
// 示例: words = [「SEND」, 「MORE」], result = 「MONEY」
// 合并为 3 行按低位列 col=0..4 竖式对齐:
// col=0: +D +E -Y -> 若 D=7,E=5,Y=2 -> bal=10 (10%10==0) -> 进位 bal/10=1
// col=1: 1 +N +R -E -> 若 N=6,R=8,E=5 -> bal=10 -> 进位 1
// col=2..4 依次校验并回溯，最终 col=5 时 bal==0 返回 true
// 【复杂度分析】
// 时间复杂度：O(10! * totalCols)，最坏情况枚举数字排列，实际因按列进位剪枝远小于上界。
// 空间复杂度：O(totalRows + totalCols)，递归栈深度与映射表大小。
// ============================================================================
// clang-format on

class Solution {
public:
    bool isAnyMapping(vector<string>& words, int row, int col, int bal, unordered_map<char, int>& letToDig,
        vector<char>& digToLet, int totalRows, int totalCols) {
        // If traversed all columns.
        // 所有列处理完毕，进位 bal 为 0 说明方程成立
        if (col == totalCols) {
            return bal == 0;
        }

        // At the end of a particular column.
        // 当前列结束，个位必须为 0 才能将进位 bal/10 带入下一列
        if (row == totalRows) {
            return (bal % 10 == 0 && isAnyMapping(words, 0, col + 1, bal / 10, letToDig, digToLet, totalRows, totalCols));
        }

        string w = words[row];

        // If the current string 'W' has no character in the ('COL')th index.
        if (col >= w.length()) {
            return isAnyMapping(words, row + 1, col, bal, letToDig, digToLet, totalRows, totalCols);
        }

        // Take the current character in the variable letter.
        char letter = w[w.length() - 1 - col];

        // Create a variable 'SIGN' to check whether we have to add it or subtract it.
        int sign;

        if (row < totalRows - 1) {
            sign = 1;
        } else {
            sign = -1;
        }

        /*
            If we have a prior valid mapping, then use that mapping.
            The second condition is for the leading zeros.
        */
        // 若字母已有映射且不违反前导零约束，直接代入累加
        if (letToDig.count(letter) && (letToDig[letter] != 0 || (letToDig[letter] == 0 && w.length() == 1) || col != w.length() - 1)) {

            return isAnyMapping(words, row + 1, col, bal + sign * letToDig[letter],
                letToDig, digToLet, totalRows, totalCols);

        }
        // Choose a new mapping.
        else {
            for (int i = 0; i < 10; i++) {

                // If 'i'th mapping is valid then select it.
                // 枚举未使用的数字 i（注意多位数首位不能为 0）并回溯
                if (digToLet[i] == '-' && (i != 0 || (i == 0 && w.length() == 1) || col != w.length() - 1)) {
                    digToLet[i] = letter;
                    letToDig[letter] = i;

                    // Call the function again with the new mapping.
                    bool x = isAnyMapping(words, row + 1, col, bal + sign * letToDig[letter],
                        letToDig, digToLet, totalRows, totalCols);

                    if (x == true) {
                        return true;
                    }

                    // Unselect the mapping.
                    digToLet[i] = '-';
                    if (letToDig.find(letter) != letToDig.end()) {
                        letToDig.erase(letter);
                    }
                }
            }
        }

        // If nothing is correct then just return false.
        return false;
    }

    bool isSolvable(vector<string>& words, string result) {
        // Add the string 'RESULT' in the vector 'WORDS'.
        words.push_back(result);

        int totalRows;
        int totalCols;

        // Initialize 'TOTALROWS' with the size of the vector.
        totalRows = words.size();

        // Find the longest string in the vector and set 'TOTALCOLS' with the size of that string.
        totalCols = 0;

        for (int i = 0; i < words.size(); i++) {

            // If the current string is the longest then update 'TOTALCOLS' with its length.
            if (totalCols < words[i].size()) {
                totalCols = words[i].size();
            }
        }

        // Create a HashMap for the letter to digit mapping.
        unordered_map<char, int> letToDig;

        // Create a vector for the digit to letter mapping.
        vector<char> digToLet(10, '-');

        return isAnyMapping(words, 0, 0, 0, letToDig, digToLet, totalRows, totalCols);
    }
};
