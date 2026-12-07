# ============================================================================
# 14. 最长公共前缀 - 方法一：字符比较
#
# 【题目描述】
# 编写一个函数来查找字符串数组中的最长公共前缀。
#
# 如果不存在公共前缀，返回空字符串 ""。
#
# 示例 1：
#
# 输入：strs = ["flower","flow","flight"]
# 输出："fl"
#
# 示例 2：
#
# 输入：strs = ["dog","racecar","car"]
# 输出：""
# 解释：输入不存在公共前缀。
#
# 提示：
#
# - 1 <= strs.length <= 200
#
# - 0 <= strs[i].length <= 200
#
# - strs[i] 如果非空，则仅由小写英文字母组成
#
# 【算法思路】
# 所有字符串的公共前缀必然也是第一个字符串 strs[0] 的前缀，因此可以把 strs[0] 作为基准，按列下标 i 从 0 开始逐列纵向扫描。
# 对于第 i 列，依次检查其余所有字符串 strs[j] 是否长度足够且第 i 个字符等于 strs[0][i]。
# 一旦发现某串长度已到尽头或字符不等，说明第 i 列无法匹配，直接返回 strs[0] 的前 i 个字符；若全列匹配通过，最终整个 strs[0] 即为最长公共前缀。
#
# 【图示推演】
# 示例：strs = [「flower」, 「flow」, 「flight」]
# i=0: 'f' == 'f' == 'f'  通过
# i=1: 'l' == 'l' == 'l'  通过
# i=2: 'o' == 'o' != 'i'  失配 -> 返回 strs[0][0..2) = 「fl」
#
# 【复杂度分析】
# - 时间复杂度：O(mn)，m 为最短字符串长度（或 strs[0] 长度），n 为字符串数量。
# - 空间复杂度：O(1)，仅使用常数级辅助变量（不计返回字符串空间）。
# ============================================================================

# @param {String[]} strs
# @return {String}
def longest_common_prefix(strs)
  return '' if strs.nil? || strs.length.zero?

  return strs[0] if strs.length == 1

  # 纵向推进列指针 idx 逐列比对
  idx = 0
  while idx < strs[0].length
    cur_char = strs[0][idx]

    str_idx = 1
    while str_idx < strs.length
      # 若其它字符串长度不足 idx，返回当前公共前缀
      return idx > 0 ? strs[0][0..idx-1] : '' if strs[str_idx].length <= idx

      # 若第 idx 列字符不一致，立即返回已匹配的公共前缀
      return '' if strs[str_idx][idx] != cur_char && idx.zero?
      return strs[0][0..idx - 1] if strs[str_idx][idx] != cur_char
      str_idx += 1
    end

    idx += 1
  end

  idx > 0 ? strs[0][0..idx] : ''
end
