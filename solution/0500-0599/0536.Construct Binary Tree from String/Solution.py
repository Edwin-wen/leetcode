# ============================================================================
# 536. 从字符串生成二叉树 - 方法一：括号计数切分 + 递归建树
#
# 【算法思路】
# 字符串遵循 「根节点值 + (左子树) + (右子树)」 的嵌套结构，且左右子树括号均可选。
# 递归函数 dfs(s) 处理当前子串：若 s 为空则返回空节点；若找不到 「(」，说明整段都是整数且无子树，直接构造叶子节点返回。
# 否则先解析首个 「(」 之前的整数作为 root->val，再从位置 p 起维护括号平衡度 cnt（遇 「(」 加 1，遇 「)」 减 1）：首次归零对应左子树边界并更新 start = i + 1，第二次归零对应右子树边界，分别剥离外层括号后递归建树。
#
# 【图示推演】
# 示例：s = 「4(2(3)(1))(6(5))」
# p=1: 根值 4，从下标 1 扫描括号平衡：
#   下标 1..9 「(2(3)(1))」 cnt 首次归零 -> root.left  = dfs(「2(3)(1)」), start = 10
#   下标 10..15 「(6(5))」  cnt 再次归零 -> root.right = dfs(「6(5)」)
# 左子树递归得 2(左3, 右1)，右子树递归得 6(左5, 右null) -> 建成目标二叉树
#
# 【复杂度分析】
# - 时间复杂度：O(n^2)，每层递归通过括号计数线性扫描并切片子串，在链状退化树下总时间为 O(n^2)，其中 n 为字符串长度。
# - 空间复杂度：O(n^2)，递归栈深度为树高 O(n)，每层切片拷贝子串，最坏占 O(n^2)（若传下标区间则可降至 O(n)）。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def str2tree(self, s: str) -> TreeNode:
        def dfs(s):
            if not s:
                return None
            # 寻找第一个左括号位置，找不到时直接返回叶子节点
            p = s.find('(')
            if p == -1:
                return TreeNode(int(s))
            root = TreeNode(int(s[:p]))
            start = p
            cnt = 0
            # 维护括号计数 cnt，当 cnt 归零时确定一对最外层括号的范围
            for i in range(p, len(s)):
                if s[i] == '(':
                    cnt += 1
                elif s[i] == ')':
                    cnt -= 1
                if cnt == 0:
                    # 首次 cnt==0 对应左子树并更新起点 start，第二次对应右子树
                    if start == p:
                        root.left = dfs(s[start + 1 : i])
                        start = i + 1
                    else:
                        root.right = dfs(s[start + 1 : i])
            return root

        return dfs(s)
