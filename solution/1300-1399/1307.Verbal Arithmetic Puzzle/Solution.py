# ============================================================================
# 1307. 口算难题 - 方法一：按列回溯 + 进位剪枝
# 【题目描述】
# 给你一个方程，左边用 words 表示，右边用 result 表示。
#
# 你需要根据以下规则检查方程是否可解：
#
# - 每个字符都会被解码成一位数字（0 - 9）。
#
# - 每对不同的字符必须映射到不同的数字。
#
# - 每个 words[i] 和 result 都会被解码成一个没有前导零的数字。
#
# - 左侧数字之和（words）等于右侧数字（result）。
#
# 如果方程可解，返回 True，否则返回 False。
#
# 示例 1：
#
# 输入：words = ["SEND","MORE"], result = "MONEY"
# 输出：true
# 解释：映射 'S'-> 9, 'E'->5, 'N'->6, 'D'->7, 'M'->1, 'O'->0, 'R'->8, 'Y'->'2'
# 所以 "SEND" + "MORE" = "MONEY" , 9567 + 1085 = 10652
#
# 示例 2：
#
# 输入：words = ["SIX","SEVEN","SEVEN"], result = "TWENTY"
# 输出：true
# 解释：映射 'S'-> 6, 'I'->5, 'X'->0, 'E'->8, 'V'->7, 'N'->2, 'T'->1, 'W'->'3', 'Y'->4
# 所以 "SIX" + "SEVEN" + "SEVEN" = "TWENTY" , 650 + 68782 + 68782 = 138214
#
# 示例 3：
#
# 输入：words = ["LEET","CODE"], result = "POINT"
# 输出：false
# 解释：不存在任何可能的映射满足该方程，因此我们返回 false。
# 请注意，两个不同的字符不能映射到同一个数字。
#
# 提示：
#
# - 2 <= words.length <= 5
#
# - 1 <= words[i].length, results.length <= 7
#
# - words[i], result 只含有大写英文字母
#
# - 表达式中使用的不同字符数最大为 10
#
# 【算法思路】
# 将 result 追加到 words 末尾，把方程转化为「前 totalRows-1 个单词之和减去最后一个单词等于 0」，并按竖式从低位列（col=0）向高位列逐列搜索。
# 每处理完一列（row == totalRows），当前列累加差值 bal 必须满足 bal % 10 == 0 才能向下一列进位 bal / 10，从而在低位即刻剪枝；同时维护字母与数字的双射并禁止多位数的最高位映射为 0。
# 【图示推演】
# 示例: words = [「SEND」, 「MORE」], result = 「MONEY」
# 合并为 3 行按低位列 col=0..4 竖式对齐:
# col=0: +D +E -Y -> 若 D=7,E=5,Y=2 -> bal=10 (10%10==0) -> 进位 bal/10=1
# col=1: 1 +N +R -E -> 若 N=6,R=8,E=5 -> bal=10 -> 进位 1
# col=2..4 依次校验并回溯，最终 col=5 时 bal==0 返回 true
# 【复杂度分析】
# 时间复杂度：O(10! * totalCols)，最坏情况枚举数字排列，实际因按列进位剪枝远小于上界。
# 空间复杂度：O(totalRows + totalCols)，递归栈深度与映射表大小。
# ============================================================================

class Solution:
    def isAnyMapping(
        self, words, row, col, bal, letToDig, digToLet, totalRows, totalCols
    ):
        # If traversed all columns.
        # 所有列处理完毕，进位 bal 为 0 即找到合法解
        if col == totalCols:
            return bal == 0

        # At the end of a particular column.
        # 当前列结束，校验 bal%10==0 并将进位 bal//10 传入下一列
        if row == totalRows:
            return bal % 10 == 0 and self.isAnyMapping(
                words, 0, col + 1, bal // 10, letToDig, digToLet, totalRows, totalCols
            )

        w = words[row]

        # If the current string 'w' has no character in the ('col')th index.
        if col >= len(w):
            return self.isAnyMapping(
                words, row + 1, col, bal, letToDig, digToLet, totalRows, totalCols
            )

        # Take the current character in the variable letter.
        letter = w[len(w) - 1 - col]

        # Create a variable 'sign' to check whether we have to add it or subtract it.
        if row < totalRows - 1:
            sign = 1
        else:
            sign = -1

        # If we have a prior valid mapping, then use that mapping.
        # The second condition is for the leading zeros.
        # 若当前字母已有映射且不产生非法前导零，直接代入
        if letter in letToDig and (
            letToDig[letter] != 0
            or (letToDig[letter] == 0 and len(w) == 1)
            or col != len(w) - 1
        ):

            return self.isAnyMapping(
                words,
                row + 1,
                col,
                bal + sign * letToDig[letter],
                letToDig,
                digToLet,
                totalRows,
                totalCols,
            )

        # Choose a new mapping.
        else:
            for i in range(10):
                # If 'i'th mapping is valid then select it.
                # 枚举未使用数字并检查前导零约束，递归失败则回溯恢复
                if digToLet[i] == "-" and (
                    i != 0 or (i == 0 and len(w) == 1) or col != len(w) - 1
                ):
                    digToLet[i] = letter
                    letToDig[letter] = i

                    # Call the function again with the new mapping.
                    if self.isAnyMapping(
                        words,
                        row + 1,
                        col,
                        bal + sign * letToDig[letter],
                        letToDig,
                        digToLet,
                        totalRows,
                        totalCols,
                    ):
                        return True

                    # Unselect the mapping.
                    digToLet[i] = "-"
                    if letter in letToDig:
                        del letToDig[letter]

        # If nothing is correct then just return false.
        return False

    def isSolvable(self, words, result):
        # Add the string 'result' in the list 'words'.
        words.append(result)

        # Initialize 'totalRows' with the size of the list.
        totalRows = len(words)

        # Find the longest string in the list and set 'totalCols' with the size of that string.
        totalCols = max(len(word) for word in words)

        # Create a HashMap for the letter to digit mapping.
        letToDig = {}

        # Create a list for the digit to letter mapping.
        digToLet = ["-"] * 10

        return self.isAnyMapping(
            words, 0, 0, 0, letToDig, digToLet, totalRows, totalCols
        )
