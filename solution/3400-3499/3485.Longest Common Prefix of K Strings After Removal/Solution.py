# ============================================================================
# 3485. 删除元素后 K 个字符串的最长公共前缀 - 方法一：字典树（Trie） + 线段树
# 【算法思路】
# 将所有单词插入字典树 Trie，每个节点记录经过该前缀的单词数 count 与深度 depth。任意 k 个字符串的最长公共前缀长度，等价于所有满足 count >= k 的 Trie 节点的最大深度。
# 统计每个深度 d 上满足 count >= k 的节点个数 globalCount[d]。删去单词 words[i] 时，只有在其路径上满足 count == k 的节点（称为脆弱节点，记录在 fragileList[i]）会在删除后跌落到 k - 1，导致对应深度的合法节点数减 1。
# 用线段树维护各深度是否仍有合法节点（叶子值：数量 > 0 时存深度 d，否则存 -1；父节点取左右最大值）。对每个 i，临时将 fragileList[i] 中各深度的计数减 1，O(1) 查询根节点最大合法深度作为 ans[i]，随后恢复线段树。
# 【图示推演】
# 以 words = [「jump」,「run」,「run」,「jump」,「run」], k = 2 为例：
#   Trie 统计：「jump」 路径深度 1..4 均 count=2；「run」 路径深度 1..3 均 count=3
#   globalCount[1..4] = [2, 2, 2, 1]（深度 4 仅 「jump」 达标）
#   脆弱深度：words[0](「jump」) 路径 count==2 -> fragileList[0] = [1, 2, 3, 4]
#             words[1](「run」)  路径 count==3 -> fragileList[1] = []
#   删除 words[0]：深度 1..4 计数减 1 -> [1, 1, 1, 0] -> 线段树最大合法深度 = 3
#   删除 words[1]：无脆弱深度 -> 线段树最大合法深度 = 4。
# 【复杂度分析】
# 时间复杂度：O(L log D)，其中 L 为所有字符串总长度，D 为最大合法深度，每个字符至多触发一次脆弱深度的更新与恢复。
# 空间复杂度：O(L * 26)，用于存储字典树节点、脆弱深度列表及线段树。
# ============================================================================

class Solution:
    def longestCommonPrefix(self, words: list[str], k: int) -> list[int]:
        n = len(words)
        ans = [0] * n
        if n - 1 < k:
            return ans

        trie = [{'count': 0, 'depth': 0, 'children': [-1] * 26}]
        # 构建字典树，记录每个节点的深度 depth 与经过次数 count
        for word in words:
            cur = 0
            for c in word:
                idx = ord(c) - 97
                if trie[cur]['children'][idx] == -1:
                    trie[cur]['children'][idx] = len(trie)
                    trie.append(
                        {
                            'count': 0,
                            'depth': trie[cur]['depth'] + 1,
                            'children': [-1] * 26,
                        }
                    )
                cur = trie[cur]['children'][idx]
                trie[cur]['count'] += 1

        max_depth = 0
        for i in range(1, len(trie)):
            if trie[i]['count'] >= k:
                max_depth = max(max_depth, trie[i]['depth'])

        global_count = [0] * (max_depth + 1)
        # 统计各深度满足 count >= k 的节点数量 global_count
        for i in range(1, len(trie)):
            node = trie[i]
            if node['count'] >= k and node['depth'] <= max_depth:
                global_count[node['depth']] += 1

        fragile_list = [[] for _ in range(n)]
        for i, word in enumerate(words):
            cur = 0
            for c in word:
                idx = ord(c) - 97
                cur = trie[cur]['children'][idx]
                # 预处理每个单词的脆弱深度（路径上 count 恰好等于 k 的节点深度）
                if trie[cur]['count'] == k:
                    fragile_list[i].append(trie[cur]['depth'])

        seg_size = max_depth
        if seg_size < 1:
            return ans

        tree = [-1] * (4 * (seg_size + 1))

        def build(idx: int, l: int, r: int) -> None:
            if l == r:
                tree[idx] = l if global_count[l] > 0 else -1
                return
            mid = (l + r) // 2
            build(idx * 2, l, mid)
            build(idx * 2 + 1, mid + 1, r)
            tree[idx] = max(tree[idx * 2], tree[idx * 2 + 1])

        def update(idx: int, l: int, r: int, pos: int, new_val: int) -> None:
            if l == r:
                tree[idx] = l if new_val > 0 else -1
                return
            mid = (l + r) // 2
            if pos <= mid:
                update(idx * 2, l, mid, pos, new_val)
            else:
                update(idx * 2 + 1, mid + 1, r, pos, new_val)
            tree[idx] = max(tree[idx * 2], tree[idx * 2 + 1])

        build(1, 1, seg_size)
        for i in range(n):
            for d in fragile_list[i]:
                # 临时在线段树中将脆弱深度计数减 1，查询根部最大值后还原
                update(1, 1, seg_size, d, global_count[d] - 1)
            res = tree[1]
            ans[i] = 0 if res == -1 else res
            for d in fragile_list[i]:
                update(1, 1, seg_size, d, global_count[d])
        return ans
