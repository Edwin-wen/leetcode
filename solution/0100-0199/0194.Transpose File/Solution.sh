# ============================================================================
# 194. 转置文件 - 方法一：awk 按列拼接转置
#
# 【题目描述】
# 给定一个文件 file.txt，转置它的内容。
#
# 你可以假设每行列数相同，并且每个字段由 ' ' 分隔。
#
# 示例：
#
# 假设 file.txt 文件内容如下：
#
# name age
# alice 21
# ryan 30
#
# 应当输出：
#
# name alice ryan
# age 21 30
#
# 【算法思路】
# 将等列数的空格分隔文本按行列转置：原第 i 列的所有字段需拼接成输出的第 i 行。
# 利用 awk 逐行扫描：对每行的每个字段 i (1..NF)，若为第 1 行 (NR == 1) 则直接初始化 res[i]；否则在原有 res[i] 末尾拼接空格与 $i。
# 全部行读入完毕后，在 END 块中按列下标 1..NF 依次打印 res[i] 即完成转置。
#
# 【图示推演】
# 输入：NR=1: name age | NR=2: alice 21 | NR=3: ryan 30
# NR=1 -> res[1]=「name」, res[2]=「age」
# NR=2 -> res[1]=「name alice」, res[2]=「age 21」
# NR=3 -> res[1]=「name alice ryan」, res[2]=「age 21 30」 -> END 逐列输出
#
# 【复杂度分析】
# - 时间复杂度：O(R * C)，遍历每个单元格一次（R 为行数，C 为列数）。
# - 空间复杂度：O(R * C)，res 数组在内存中缓存转置后的全部文本。
# ============================================================================

# 文件按行扫描、按列号聚合到 res[i]，最后在 END 块逐列输出完成矩阵转置
# Read from the file file.txt and print its transposed content to stdout.
# 启动单引号包裹的多行 awk 脚本（内部利用 NR==1 初始化列串，后续行追加空格与当前字段）
awk '
{
  for (i=1; i<=NF; i++) {
    if(NR == 1) {
      res[i] = re$i
    } else {
      res[i] = res[i]" "$i
    }
  }
}END {
  for (i=1;i<=NF;i++) {
    print res[i]
  }
}
' file.txt