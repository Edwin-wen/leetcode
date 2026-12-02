# ============================================================================
# 288. 单词的唯一缩写 - 方法一：哈希表按缩写分组
#
# 【算法思路】
# 单词缩写规则为：若长度小于 3 则保持原词不变；否则取首字母 + 中间字符数(n - 2) + 尾字母。
# 初始化时建立哈希表 d，将字典中每个单词 s 按其缩写 abbr(s) 分组存入集合 d[abbr(s)] 中（去重）。
# 查询 isUnique(word) 时计算 s = abbr(word)：若 s 不在 d 中，说明字典中没有任何词有相同缩写；若 s 在 d 中，则当且仅当集合 d[s] 中所有元素都等于 word（即集合大小恰好为 1 且唯一元素为 word）时返回 true。
#
# 【图示推演】
# 示例：dictionary = [「deer」, 「door」, 「cake」, 「card」]
# 预处理哈希表 d：
#   「d2r」 -> {「deer」, 「door」}
#   「c2e」 -> {「cake」}
#   「c2d」 -> {「card」}
# 查询「dear」-> 缩写「d2r」-> 集合含两个不同词 -> false
# 查询「cart」-> 缩写「c2t」-> 不在 d 中 -> true
# 查询「cake」-> 缩写「c2e」-> 集合仅含「cake」本身 -> true
#
# 【复杂度分析】
# - 时间复杂度：初始化 O(L)，L 为字典所有单词总字符数；单次查询 O(k)，k 为查询词长度（视单词长度为常数则为 O(1)）。
# - 空间复杂度：O(L)，哈希表存储字典中去重后的单词及其缩写。
# ============================================================================

class ValidWordAbbr:
    def __init__(self, dictionary: list[str]):
        self.d = defaultdict(set)
        for s in dictionary:
            # 预处理字典：将相同缩写的单词聚集到同一集合
            self.d[self.abbr(s)].add(s)

    def isUnique(self, word: str) -> bool:
        s = self.abbr(word)
        # 缩写未出现或集合中全部单词都等于 word 时返回 True
        return s not in self.d or all(word == t for t in self.d[s])

    def abbr(self, s: str) -> str:
        # 长度小于 3 取原词，否则生成「首字母 + (长度-2) + 尾字母」
        return s if len(s) < 3 else s[0] + str(len(s) - 2) + s[-1]


# Your ValidWordAbbr object will be instantiated and called as such:
# obj = ValidWordAbbr(dictionary)
# param_1 = obj.isUnique(word)
