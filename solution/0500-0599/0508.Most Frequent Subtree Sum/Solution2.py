# ============================================================================
# 508. 出现次数最多的子树元素和 - 方法二：哈希表 + 显式栈后序遍历
#
# 【题目描述】
# 给你一个二叉树的根结点 root ，请返回出现次数最多的子树元素和。如果有多个元素出现的次数相同，返回所有出现次数最多的子树元素和（不限顺序）。
#
# 一个结点的 「子树元素和」 定义为以该结点为根的二叉树上所有结点的元素之和（包括结点本身）。
#
# 示例 1：
#
# [图示见题面]
#
# 输入: root = [5,2,-3]
# 输出: [2,-3,4]
#
# 示例 2：
#
# [图示见题面]
#
# 输入: root = [5,2,-5]
# 输出: [2]
#
# 提示:
#
# - 节点数在 [1, 10^4] 范围内
#
# - -10^5 <= Node.val <= 10^5
#
# 【算法思路】
# 为避免极端退化链树（节点数达 10^4）导致递归调用栈溢出，使用显式栈模拟后序遍历：每个栈帧记录 (node, state)，state=0 表示首次展开，先压回 (node, 1) 再压入右、左子节点。
# 当以 state=1 弹出时，左右子树和已计算并保存在映射 sub 中，由此算得当前子树和 s 并更新频次表 cnt 与 sub[node]，最后筛选出现次数等于最大频次 mx 的全部子树和。
#
# 【图示推演】
# 显式栈后序流转：
# 弹出 (node, 0) -> 入栈 (node, 1), (right, 0), (left, 0)
# 待左右子树均以 state=1 算完并写入 sub 后，弹出 (node, 1)：
# s = node.val + sub[left] + sub[right] -> 更新 cnt[s] 与 sub[node]
#
# 【复杂度分析】
# 时间复杂度 O(n)，空间复杂度 O(n)。
#
# 【语言实现说明】
# Python 使用 id(node) 作为子问题字典 sub 的键，无需 TreeNode 可哈希。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def findFrequentTreeSum(self, root: Optional[TreeNode]) -> list[int]:
        cnt = Counter()
        sub = {}
        stk = [(root, 0)]
        while stk:
            node, state = stk.pop()
            if node is None:
                continue
            # 状态 0 时将节点标记为 1 并先右后左压入子节点
            if state == 0:
                stk.append((node, 1))
                stk.append((node.right, 0))
                stk.append((node.left, 0))
                continue
            # 使用对象地址 id 作为键读取左右子树的子树和
            l = sub[id(node.left)] if node.left is not None else 0
            r = sub[id(node.right)] if node.right is not None else 0
            s = l + r + node.val
            # 统计当前子树和频次并存入 sub 映射
            cnt[s] += 1
            sub[id(node)] = s
        if not cnt:
            return []
        mx = max(cnt.values())
        return [k for k, v in cnt.items() if v == mx]
