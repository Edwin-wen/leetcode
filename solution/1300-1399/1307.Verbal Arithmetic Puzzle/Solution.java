// clang-format off
// ============================================================================
// 1307. 口算难题 - 方法一：按列回溯 + 进位剪枝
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
    private boolean isAnyMapping(List<String> words, int row, int col, int bal,
        HashMap<Character, Integer> letToDig, char[] digToLet, int totalRows, int totalCols) {
        // If traversed all columns.
        // 所有列遍历完成，进位为 0 则方程有解
        if (col == totalCols) {
            return bal == 0;
        }

        // At the end of a particular column.
        // 一列结束时校验 bal%10==0，并将进位 bal/10 传入下一列
        if (row == totalRows) {
            return (bal % 10 == 0
                && isAnyMapping(
                    words, 0, col + 1, bal / 10, letToDig, digToLet, totalRows, totalCols));
        }

        String w = words.get(row);

        // If the current string 'w' has no character in the ('col')th index.
        if (col >= w.length()) {
            return isAnyMapping(words, row + 1, col, bal, letToDig, digToLet, totalRows, totalCols);
        }

        // Take the current character in the variable letter.
        char letter = w.charAt(w.length() - 1 - col);

        // Create a variable 'sign' to check whether we have to add it or subtract it.
        int sign = (row < totalRows - 1) ? 1 : -1;

        // If we have a prior valid mapping, then use that mapping.
        // The second condition is for the leading zeros.
        // 字母已有合法映射（非非法前导零）时直接代入计算
        if (letToDig.containsKey(letter)
            && (letToDig.get(letter) != 0 || (letToDig.get(letter) == 0 && w.length() == 1)
                || col != w.length() - 1)) {

            return isAnyMapping(words, row + 1, col, bal + sign * letToDig.get(letter), letToDig,
                digToLet, totalRows, totalCols);

        } else {
            // Choose a new mapping.
            for (int i = 0; i < 10; i++) {
                // If 'i'th mapping is valid then select it.
                // 枚举空闲数字 i 并维护双向映射，递归失败时撤销选择
                if (digToLet[i] == '-'
                    && (i != 0 || (i == 0 && w.length() == 1) || col != w.length() - 1)) {
                    digToLet[i] = letter;
                    letToDig.put(letter, i);

                    // Call the function again with the new mapping.
                    if (isAnyMapping(words, row + 1, col, bal + sign * letToDig.get(letter),
                            letToDig, digToLet, totalRows, totalCols)) {
                        return true;
                    }

                    // Unselect the mapping.
                    digToLet[i] = '-';
                    letToDig.remove(letter);
                }
            }
        }

        // If nothing is correct then just return false.
        return false;
    }

    public boolean isSolvable(String[] wordsArr, String result) {
        // Add the string 'result' in the list 'words'.
        List<String> words = new ArrayList<>();
        for (String word : wordsArr) {
            words.add(word);
        }
        words.add(result);

        int totalRows = words.size();

        // Find the longest string in the list and set 'totalCols' with the size of that string.
        int totalCols = 0;
        for (String word : words) {
            if (totalCols < word.length()) {
                totalCols = word.length();
            }
        }

        // Create a HashMap for the letter to digit mapping.
        HashMap<Character, Integer> letToDig = new HashMap<>();

        // Create a char array for the digit to letter mapping.
        char[] digToLet = new char[10];
        for (int i = 0; i < 10; i++) {
            digToLet[i] = '-';
        }

        return isAnyMapping(words, 0, 0, 0, letToDig, digToLet, totalRows, totalCols);
    }
}
