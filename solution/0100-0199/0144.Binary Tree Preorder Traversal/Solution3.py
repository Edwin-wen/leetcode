# ============================================================================
# 144. 二叉树的前序遍历 - 方法三：Morris 实现前序遍历
#
# 【题目描述】
# 给你二叉树的根节点 root ，返回它节点值的 前序 遍历。
#
# 示例 1：
#
# 输入：root = [1,null,2,3]
#
# 输出：[1,2,3]
#
# 解释：
#
# [图示见题面]
#
# 示例 2：
#
# 输入：root = [1,2,3,4,5,null,8,null,null,6,7,9]
#
# 输出：[1,2,4,5,6,7,3,8,9]
#
# 解释：
#
# [图示见题面]
#
# 示例 3：
#
# 输入：root = []
#
# 输出：[]
#
# 示例 4：
#
# 输入：root = [1]
#
# 输出：[1]
#
# 提示：
#
# - 树中节点数目在范围 [0, 100] 内
#
# - -100 <= Node.val <= 100
#
# 进阶：递归算法很简单，你可以通过迭代算法完成吗？
#
# 【算法思路】
# Morris 遍历利用叶节点的空闲右指针建立临时「线索」，省去栈空间：
# 1. 若 root 无左子树，记录 root->val 后直接向右子树 root->right 移动；
# 2. 若 root 有左子树，找到左子树的最右节点 prev（中序前驱）：
#    - 若 prev->right 为空：说明首次访问 root，记录 root->val，令 prev->right = root 建立回溯线索，进入 root->left；
#    - 若 prev->right == root：说明左子树已遍历完毕且通过线索回到 root，断开 prev->right = nullptr 恢复树结构，进入 root->right。
#
# 【图示推演】
# 以 root = [1, 2, 3] (1 左为 2、右为 3) 为例：
# 1) root=1 有左子 2，prev=2，2.right=null -> 记录 1，连线 2.right=1，root=2
# 2) root=2 无左子 -> 记录 2，沿线索回到 root=2.right=1
# 3) root=1 再次找到 prev=2，2.right==1 -> 断线 2.right=null，root=3
# 4) root=3 无左子 -> 记录 3，结束 => ans = [1, 2, 3]
#
# 【复杂度分析】
# 时间复杂度：O(n)，每条边最多被寻找前驱与遍历各经过常数次。
# 空间复杂度：O(1)，仅使用常数个指针变量。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def preorderTraversal(self, root: Optional[TreeNode]) -> list[int]:
        ans = []
        while root:
            # 无左子树时记录节点值，直接沿 right 指针前进
            if root.left is None:
                ans.append(root.val)
                root = root.right
            else:
                # 查找左子树最右端节点 prev 作为回溯桥梁
                prev = root.left
                while prev.right and prev.right != root:
                    prev = prev.right
                # 首次访问：前序记录 val 并把 prev.right 指向 root
                if prev.right is None:
                    ans.append(root.val)
                    prev.right = root
                    root = root.left
                else:
                    # 二次回到 root：恢复 prev.right 为 None 并向右子树推进
                    prev.right = None
                    root = root.right
        return ans
