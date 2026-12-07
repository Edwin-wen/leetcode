# ============================================================================
# 192. 统计词频 - 方法一：Unix 管道组合统计
#
# 【题目描述】
# 写一个 bash 脚本以统计一个文本文件 words.txt 中每个单词出现的频率。
#
# 为了简单起见，你可以假设：
#
# - words.txt只包括小写字母和 ' ' 。
#
# - 每个单词只由小写字母组成。
#
# - 单词间由一个或多个空格字符分隔。
#
# 示例:
#
# 假设 words.txt 内容如下：
#
# the day is sunny the the
# the sunny is is
#
# 你的脚本应当输出（以词频降序排列）：
#
# the 4
# is 3
# sunny 2
# day 1
#
# 说明:
#
# - 不要担心词频相同的单词的排序问题，每个单词出现的频率都是唯一的。
#
# - 你可以使用一行 Unix pipes 实现吗？
#
# 【算法思路】
# 题目要求统计 words.txt 中每个单词的出现频率并按词频降序输出「单词 次数」。
# 利用标准 Unix 文本处理管道串行完成：先用 tr -s 把连续空格压缩并替换为换行符，将输入拆成每行一个单词；再用 sort 排序使相同单词相邻，方便 uniq -c 去重计数；最后通过 sort -nr 按计数数值降序排列，并用 awk 交换列序输出「单词 次数」。
#
# 【图示推演】
# 输入：the day is sunny the the ╱ the sunny is is
# 1) tr -s ' ' '╲n' -> 每行一词：the, day, is, sunny, the, the, the, sunny, is, is
# 2) sort | uniq -c -> 1 day ╱ 3 is ╱ 2 sunny ╱ 4 the
# 3) sort -nr | awk '{print $2, $1}' -> the 4 ╱ is 3 ╱ sunny 2 ╱ day 1
#
# 【复杂度分析】
# - 时间复杂度：O(w log w)，主要瓶颈在两次排序（w 为文件总单词数）。
# - 空间复杂度：O(w)，管道中排序缓冲区占用与单词数量成正比的空间。
# ============================================================================

# Read from the file words.txt and output the word frequency list to stdout.
# 切分单词 -> 排序聚合计数 -> 按频次数值降序 -> 调换「次数 单词」为「单词 次数」
cat words.txt | tr -s ' ' '\n' | sort | uniq -c | sort -nr | awk '{print $2, $1}'