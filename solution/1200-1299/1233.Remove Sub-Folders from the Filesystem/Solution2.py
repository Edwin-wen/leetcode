# ============================================================================
# 1233. 删除子文件夹 - 方法二：字典树
#
# 【题目描述】
# 你是一位系统管理员，手里有一份文件夹列表 folder，你的任务是要删除该列表中的所有 子文件夹，并以 任意顺序 返回剩下的文件夹。
#
# 如果文件夹 folder[i] 位于另一个文件夹 folder[j] 下，那么 folder[i] 就是 folder[j] 的 子文件夹 。folder[j] 的子文件夹必须以 folder[j] 开头，后跟一个 "/"。例如，"/a/b" 是 "/a" 的一个子文件夹，但 "/b" 不是 "/a/b/c" 的一个子文件夹。
#
# 文件夹的「路径」是由一个或多个按以下格式串联形成的字符串：'/' 后跟一个或者多个小写英文字母。
#
# - 例如，"/leetcode" 和 "/leetcode/problems" 都是有效的路径，而空字符串和 "/" 不是。
#
# 示例 1：
#
# 输入：folder = ["/a","/a/b","/c/d","/c/d/e","/c/f"]
# 输出：["/a","/c/d","/c/f"]
# 解释："/a/b" 是 "/a" 的子文件夹，而 "/c/d/e" 是 "/c/d" 的子文件夹。
#
# 示例 2：
#
# 输入：folder = ["/a","/a/b/c","/a/b/d"]
# 输出：["/a"]
# 解释：文件夹 "/a/b/c" 和 "/a/b/d" 都会被删除，因为它们都是 "/a" 的子文件夹。
#
# 示例 3：
#
# 输入: folder = ["/a/b/c","/a/b/ca","/a/b/d"]
# 输出: ["/a/b/c","/a/b/ca","/a/b/d"]
#
# 提示：
#
# - 1 <= folder.length <= 4 * 10^4
#
# - 2 <= folder[i].length <= 100
#
# - folder[i] 只包含小写字母和 '/'
#
# - folder[i] 总是以字符 '/' 起始
#
# - folder 每个元素都是 唯一 的
#
# 【算法思路】
# 按 '/' 将每条路径切分为目录分量并依次插入字典树，在路径终点节点记录该文件夹的下标 fid（非终点为 -1）。
# 构建完成后从根节点进行 DFS：一旦遇到 fid != -1 的节点，说明该路径是一个顶层保留文件夹，直接将其下标加入答案并剪枝返回，不再访问其子树（子树均为其子文件夹）。
# 最后根据收集到的下标列表还原对应的文件夹路径返回。
#
# 【图示推演】
# 输入: [「/a」, 「/a/b」, 「/c/d」, 「/c/d/e」]
# Trie: root -> a(fid=0) -> b(fid=1)
#       root -> c(-1) -> d(fid=2) -> e(fid=3)
# DFS 遇 a(fid=0) 收集并剪枝(跳过 b); 经 c 遇 d(fid=2) 收集并剪枝(跳过 e)
#
# 【复杂度分析】
# 时间复杂度：O(nm)，其中 n 为文件夹数量，m 为路径最大长度，每个路径分量仅插入与访问一次。
# 空间复杂度：O(nm)，用于存储字典树节点与路径分量。
# ============================================================================

class Trie:
    def __init__(self):
        self.children = {}
        self.fid = -1

    def insert(self, i, f):
        node = self
        # 按斜杠切分路径分量并跳过开头的空串，逐层插入字典树
        ps = f.split('/')
        for p in ps[1:]:
            if p not in node.children:
                node.children[p] = Trie()
            node = node.children[p]
        # 在终点节点标记当前文件夹下标
        node.fid = i

    def search(self):
        def dfs(root):
            # DFS 碰到终点节点即收集并直接返回，自动过滤其子树
            if root.fid != -1:
                ans.append(root.fid)
                return
            for child in root.children.values():
                dfs(child)

        ans = []
        dfs(self)
        return ans


class Solution:
    def removeSubfolders(self, folder: list[str]) -> list[str]:
        trie = Trie()
        for i, f in enumerate(folder):
            trie.insert(i, f)
        return [folder[i] for i in trie.search()]
