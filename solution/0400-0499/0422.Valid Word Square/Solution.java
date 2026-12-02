// clang-format off
// ============================================================================
// 422. 有效的单词方块 - 方法一：矩阵对称性遍历检查
//
// 【算法思路】
// 有效单词方块的充要条件是：对于任意存在的字符坐标 (i, j)，其对称位置 (j, i) 必须存在且字符相等，即 words[i][j] == words[j][i]。
// 注意每行单词长度可能不等，若出现行越界（j >= words.length）或列越界（i >= words[j].length），说明某一行比对应列更长，无法对称匹配，直接返回 false。
// 逐行逐列检查所有字符，若全部匹配则返回 true。
//
// 【图示推演】
// 以 words = [「abcd」, 「bnrt」, 「crm」, 「dt」] 为例（检查对称坐标 (i, j) 与 (j, i)）：
//   (0,1)=「b」 == (1,0)=「b」
//   (0,2)=「c」 == (2,0)=「c」
//   (0,3)=「d」 == (3,0)=「d」
//   (1,2)=「r」 == (2,1)=「r」, (1,3)=「t」 == (3,1)=「t」, (2,2)=「m」
//   所有存在位置均满足对称相等 -> 返回 true
//
// 【复杂度分析】
// 时间复杂度：O(S)，S 为所有单词字符总长度（最坏 O(m * maxLen)）。
// 空间复杂度：O(1)，无需构造转置字符串，仅使用常数辅助变量。
// ============================================================================
// clang-format on

class Solution {
    public boolean validWordSquare(List<String> words) {
        int m = words.size();
        for (int i = 0; i < m; ++i) {
            int n = words.get(i).length();
            for (int j = 0; j < n; ++j) {
                // 校验对称位置 (j, i) 对应的行号和列号均在合法范围内
                if (j >= m || i >= words.get(j).length()) {
                    return false;
                }
                // 比对第 i 行第 j 列与第 j 行第 i 列字符是否相同
                if (words.get(i).charAt(j) != words.get(j).charAt(i)) {
                    return false;
                }
            }
        }
        // 所有位置均对称匹配
        return true;
    }
}