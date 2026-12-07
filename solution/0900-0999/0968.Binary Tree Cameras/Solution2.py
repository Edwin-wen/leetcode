# ============================================================================
# 968. 监控二叉树 - 方法二：显式栈上的树形 DP
#
# 【题目描述】
# 给定一个二叉树，我们在树的节点上安装摄像头。
#
# 节点上的每个摄影头都可以监视其父对象、自身及其直接子对象。
#
# 计算监控树的所有节点所需的最小摄像头数量。
#
# 示例 1：
#
# [图示见题面]
#
# 输入：[0,0,null,0,0]
# 输出：1
# 解释：如图所示，一台摄像头足以监控所有节点。
#
# 示例 2：
#
# [图示见题面]
#
# 输入：[0,0,null,0,null,0,null,null,0]
# 输出：2
# 解释：需要至少两个摄像头来监视树的所有节点。 上图显示了摄像头放置的有效位置之一。
#
# 提示：
#
# - 给定树的节点数的范围是 [1, 1000]。
#
# - 每个节点的值都是 0。
#
# 【算法思路】
# 树节点最多 1000 个，若二叉树退化为单链，递归后序遍历可能引发调用栈溢出，因此改用显式栈模拟后序遍历。
# 为每个栈帧附带状态标记（0 表示首次访问展开子树，1 表示子树已处理完毕进行状态汇总），按「根(1) -> 右(0) -> 左(0)」顺序压栈。
# 当以状态 1 弹出节点时，其左右子树的 (a, b, c) 三元组已存入哈希映射中，按树形 DP 转移式合并并记录结果即可。
#
# 【图示推演】
# 显式栈模拟后序遍历过程（示例 root -> left -> right）：
#   1. 弹出 (root, 0)：压入 (root, 1), (right, 0), (left, 0)
#   2. 处理 left（展开并汇总）-> sub[left] = (la, lb, lc)
#   3. 处理 right（展开并汇总）-> sub[right] = (ra, rb, rc)
#   4. 弹出 (root, 1)：读取 sub[left] 与 sub[right] 计算 (a, b, c) 存入 sub[root]
#   最终返回 min(sub[root][0], sub[root][1])。
#
# 【复杂度分析】
# 时间复杂度 O(n)，空间复杂度 O(n)，显式栈与哈希表各占用 O(n) 空间。
#
# 【语言实现说明】
# Python 版以 id(node) 作为字典键值索引节点状态，避免依赖 TreeNode 的可哈希性。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def minCameraCover(self, root: Optional[TreeNode]) -> int:
        if root is None:
            return 0
        stk = [(root, 0)]
        sub = {}
        while stk:
            node, state = stk.pop()
            if node is None:
                continue
            # 首次展开节点：先压入回溯标记 (node, 1)，再按右左顺序压入子节点
            if state == 0:
                stk.append((node, 1))
                stk.append((node.right, 0))
                stk.append((node.left, 0))
                continue
            # 汇总阶段读取左右子树以 id 为键存储的 (a, b, c) 状态，空子树取 (inf, 0, 0)
            la, lb, lc = sub[id(node.left)] if node.left is not None else (inf, 0, 0)
            ra, rb, rc = sub[id(node.right)] if node.right is not None else (inf, 0, 0)
            # 计算当前节点装摄像头、被子覆盖、未覆盖三种状态的最小摄像头数
            a = min(la, lb, lc) + min(ra, rb, rc) + 1
            b = min(la + rb, lb + ra, la + ra)
            c = lb + rb
            # 以节点内存标识 id(node) 为键存入状态表
            sub[id(node)] = (a, b, c)
        a, b, _ = sub[id(root)]
        return min(a, b)
