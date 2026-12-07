# ============================================================================
# 3720. 大于目标字符串的最小字典序排列 - 方法一：贪心 + 回退
#
# 【算法思路】
# 1. 严格大于 target 且字典序最小的排列，结构必然是「尽可能长的公共前缀 + 分歧位放一个比 target[i] 大的最小可用字符 + 剩余字符升序排列」。
# 2. 先统计 s 中各字母频次 cnt，从左到右尽量与 target 逐位匹配，得到最长公共前缀。
# 3. 再从最长前缀末尾开始向前枚举分歧位置 i：尝试找一个大于 target[i] 且仍有剩余的最小字符，找到则立即将剩余字符按升序拼在后面返回；否则将前缀中已消耗的 target[i - 1] 归还 cnt 并继续回退。若全部失败则返回空串。
#
# 【图示推演】
# 示例: s = 「abc」, target = 「bba」
#   cnt = {a:1, b:1, c:1}
#   匹配前缀: i=0 匹配 'b' (cnt={a:1,c:1}); i=1 'b' 不足 -> 最长前缀 「b」(len=1)
#   回退枚举 i=1 (target[1]='b'): 找 >'b' 的最小剩余字符 -> 'c'
#   剩余字符升序为 「a」 -> 拼接 「b」 + 「c」 + 「a」 = 「bca」
#
# 【复杂度分析】
# 时间复杂度：O(n * |Σ|)，其中 n 为字符串长度，|Σ| = 26，每个回退位置最多扫描 26 个字母。
# 空间复杂度：O(n + |Σ|)，用于存储结果与字符计数数组。
# ============================================================================

class Solution:
    def lexGreaterPermutation(self, s: str, target: str) -> str:
        cnt = Counter(s)
        n = len(target)
        ans = []
        # 从左到右尽可能多地匹配 target，构造最长公共前缀
        for c in target:
            if cnt[c] == 0:
                break
            cnt[c] -= 1
            ans.append(c)
        for i in range(len(ans), -1, -1):
            if i < n:
                for c in ascii_lowercase:
                    # 在分歧位 i 寻找大于 target[i] 的最小可用字符，剩余字符升序拼接
                    if c > target[i] and cnt[c] > 0:
                        cnt[c] -= 1
                        rest = ''.join(x * cnt[x] for x in ascii_lowercase)
                        return ''.join(ans[:i]) + c + rest
            if i > 0:
                # 当前位置无更大字符可用，将前一位字符归还计数并继续回退
                cnt[ans[i - 1]] += 1
        return ''
